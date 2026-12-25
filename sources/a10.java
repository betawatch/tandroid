// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class a10 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a10(cq7 cq7Var, long j, ns0 ns0Var) {
        this.a = (byte) 4;
        this.c = cq7Var;
        this.b = j;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                k10 k10Var = (k10) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = k10Var.e2;
                k10Var.U1.setLoading(false);
                k10Var.t2 = false;
                if (bool != null) {
                    boolean z = j > 0;
                    q51 q51Var = new q51(k10Var.getContext(), k10Var.K0);
                    q51Var.a.setImageResource(R.drawable.filled_gift_sell_24);
                    String M0 = uo6.M0(z ? 2131750187 : 2131750186, null);
                    TextView textView = q51Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(cn.o());
                    String a0 = uo6.a0(null, null, 2131750222, Integer.valueOf(k10Var.f2.d.gifts_per_round));
                    TextView textView2 = q51Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    k10Var.Y0();
                    u51.f(frameLayout, q51Var, 2750).j();
                    zfb.v(k10Var.a, false).n(null, false, true);
                }
                if (str != null) {
                    k10Var.Y0();
                    new b61(frameLayout, k10Var.K0).Q(R.raw.error, 36, uo6.a0(null, null, 2131743327, str)).j();
                    break;
                }
                break;
            case 1:
                e eVar = (e) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    xt2.d(1, -j, eVar);
                    break;
                } else if (!TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                    b61.b0(eVar).g0(tL_error, false);
                    break;
                } else {
                    xt2.d(2, -j, eVar);
                    break;
                }
            case 2:
                k55 k55Var = (k55) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                LongSparseArray longSparseArray = k55Var.e;
                if (tL_StarGiftAuctionState != null) {
                    k55Var.getMessagesController().p4(tL_StarGiftAuctionState.users, false);
                    k55Var.getMessagesController().i4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool2 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool2)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        k55Var.j(j2, new moc((Object) k55Var, j2, (TLObject) tL_StarGiftAuctionState, (byte) 3));
                        break;
                    } else {
                        k55Var.f(j2, tL_StarGiftAuctionState);
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.I1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    cn.g3(new gj2((Object) launchActivity, (Object) l, this.b, (byte) 28));
                    break;
                }
                break;
            default:
                cq7 cq7Var = (cq7) obj3;
                if (((TLRPC.Bool) obj) != null) {
                    cq7Var.j3(0, j, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ a10(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
