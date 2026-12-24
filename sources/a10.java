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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a10 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a10(pq7 pq7Var, long j, os0 os0Var) {
        this.a = (byte) 4;
        this.c = pq7Var;
        this.b = j;
    }

    @Override // dyc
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
                    s51 s51Var = new s51(k10Var.getContext(), k10Var.K0);
                    s51Var.a.setImageResource(R.drawable.filled_gift_sell_24);
                    String M0 = xo6.M0(z ? 2131750188 : 2131750187, null);
                    TextView textView = s51Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(cn.o());
                    String a0 = xo6.a0(null, null, 2131750223, Integer.valueOf(k10Var.f2.d.gifts_per_round));
                    TextView textView2 = s51Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    k10Var.Y0();
                    w51.f(frameLayout, s51Var, 2750).j();
                    ygb.v(k10Var.a, false).n(null, false, true);
                }
                if (str != null) {
                    k10Var.Y0();
                    new d61(frameLayout, k10Var.K0).Q(R.raw.error, 36, xo6.a0(null, null, 2131743324, str)).j();
                    break;
                }
                break;
            case 1:
                e eVar = (e) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    zt2.d(1, -j, eVar);
                    break;
                } else if (!TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                    d61.b0(eVar).g0(tL_error, false);
                    break;
                } else {
                    zt2.d(2, -j, eVar);
                    break;
                }
            case 2:
                m55 m55Var = (m55) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                LongSparseArray longSparseArray = m55Var.e;
                if (tL_StarGiftAuctionState != null) {
                    m55Var.getMessagesController().o4(tL_StarGiftAuctionState.users, false);
                    m55Var.getMessagesController().h4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool2 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool2)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        m55Var.j(j2, new vpc((Object) m55Var, j2, (TLObject) tL_StarGiftAuctionState, (byte) 3));
                        break;
                    } else {
                        m55Var.f(j2, tL_StarGiftAuctionState);
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.J1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    cn.g3(new ij2((Object) launchActivity, (Object) l, this.b, (byte) 28));
                    break;
                }
                break;
            default:
                pq7 pq7Var = (pq7) obj3;
                if (((TLRPC.Bool) obj) != null) {
                    pq7Var.i3(0, j, true);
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
