// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class f00 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f00(gg7 gg7Var, long j, dr0 dr0Var) {
        this.a = (byte) 4;
        this.c = gg7Var;
        this.b = j;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                p00 p00Var = (p00) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = p00Var.e2;
                p00Var.U1.setLoading(false);
                p00Var.t2 = false;
                if (bool != null) {
                    boolean z = j > 0;
                    y31 y31Var = new y31(p00Var.getContext(), p00Var.K0);
                    y31Var.a.setImageResource(R.drawable.filled_gift_sell_24);
                    String M0 = rf6.M0(z ? 2131750187 : 2131750186, null);
                    TextView textView = y31Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(pm.o());
                    String a0 = rf6.a0(null, null, 2131750222, Integer.valueOf(p00Var.f2.d.gifts_per_round));
                    TextView textView2 = y31Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    p00Var.Y0();
                    c41.f(frameLayout, y31Var, 2750).j();
                    l0b.v(p00Var.a, false).n(null, false, true);
                }
                if (str != null) {
                    p00Var.Y0();
                    new j41(frameLayout, p00Var.K0).Q(R.raw.error, 36, rf6.a0(null, null, 2131743291, str)).j();
                    break;
                }
                break;
            case 1:
                e eVar = (e) obj3;
                jxb jxbVar = (jxb) obj2;
                if (jxbVar == null) {
                    qoh.d(1, -j, eVar);
                    break;
                } else if (!TextUtils.equals("COMMUNITY_REQUEST_CREATED", jxbVar.text)) {
                    j41.b0(eVar).f0(jxbVar, false);
                    break;
                } else {
                    qoh.d(2, -j, eVar);
                    break;
                }
            case 2:
                ry4 ry4Var = (ry4) obj3;
                zqd zqdVar = (zqd) obj;
                LongSparseArray longSparseArray = ry4Var.e;
                if (zqdVar != null) {
                    ry4Var.getMessagesController().o4(zqdVar.users, false);
                    ry4Var.getMessagesController().h4(zqdVar.chats, false);
                    Boolean bool2 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool2)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        ry4Var.j(j2, new qbf((Object) ry4Var, j2, (TLObject) zqdVar, (byte) 3));
                        break;
                    } else {
                        ry4Var.f(j2, zqdVar);
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.I1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    pm.h3(new bf2((Object) launchActivity, (Object) l, this.b, (byte) 28));
                    break;
                }
                break;
            default:
                gg7 gg7Var = (gg7) obj3;
                if (((TLEnumObject) obj) != null) {
                    gg7Var.h3(0, j, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ f00(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
