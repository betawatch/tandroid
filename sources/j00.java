// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j00 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j00(gj7 gj7Var, long j, lr0 lr0Var) {
        this.a = (byte) 4;
        this.c = gj7Var;
        this.b = j;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                t00 t00Var = (t00) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = t00Var.e2;
                t00Var.U1.setLoading(false);
                t00Var.t2 = false;
                if (bool != null) {
                    boolean z = j > 0;
                    j41 j41Var = new j41(t00Var.getContext(), t00Var.K0);
                    j41Var.a.setImageResource(R.drawable.filled_gift_sell_24);
                    String M0 = ki6.M0(z ? 2131750187 : 2131750186, null);
                    TextView textView = j41Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(nm.o());
                    String a0 = ki6.a0(null, null, 2131750222, Integer.valueOf(t00Var.f2.d.gifts_per_round));
                    TextView textView2 = j41Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    t00Var.Y0();
                    n41.f(frameLayout, j41Var, 2750).j();
                    o5b.v(t00Var.a, false).n(null, false, true);
                }
                if (str != null) {
                    t00Var.Y0();
                    new u41(frameLayout, t00Var.K0).Q(R.raw.error, 36, ki6.a0(null, null, 2131743327, str)).j();
                    break;
                }
                break;
            case 1:
                e eVar = (e) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    cr2.d(1, -j, eVar);
                    break;
                } else if (!TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                    u41.b0(eVar).g0(tL_error, false);
                    break;
                } else {
                    cr2.d(2, -j, eVar);
                    break;
                }
            case 2:
                g15 g15Var = (g15) obj3;
                nfd nfdVar = (nfd) obj;
                LongSparseArray longSparseArray = g15Var.e;
                if (nfdVar != null) {
                    g15Var.getMessagesController().q4(nfdVar.users, false);
                    g15Var.getMessagesController().j4(nfdVar.chats, false);
                    Boolean bool2 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool2)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        g15Var.j(j2, new wze((Object) g15Var, j2, (TLObject) nfdVar, (byte) 3));
                        break;
                    } else {
                        g15Var.f(j2, nfdVar);
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.I1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    nm.h3(new ng2((Object) launchActivity, (Object) l, this.b, (byte) 28));
                    break;
                }
                break;
            default:
                gj7 gj7Var = (gj7) obj3;
                if (((TLEnumObject) obj) != null) {
                    gj7Var.j3(0, j, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ j00(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
