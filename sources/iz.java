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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ iz(yg7 yg7Var, long j, mq0 mq0Var) {
        this.a = (byte) 4;
        this.c = yg7Var;
        this.b = j;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                sz szVar = (sz) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = szVar.b2;
                szVar.R1.setLoading(false);
                szVar.q2 = false;
                if (bool != null) {
                    boolean z = j > 0;
                    p31 p31Var = new p31(szVar.getContext(), szVar.H0);
                    p31Var.a.setImageResource(R.drawable.filled_gift_sell_24);
                    String M0 = of6.M0(z ? 2131750260 : 2131750259, null);
                    TextView textView = p31Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(ol.o());
                    String a0 = of6.a0(null, null, 2131750295, Integer.valueOf(szVar.c2.d.gifts_per_round));
                    TextView textView2 = p31Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    szVar.X0();
                    t31.f(frameLayout, p31Var, 2750).j();
                    b3b.v(szVar.a, false).n(null, false, true);
                }
                if (str != null) {
                    szVar.X0();
                    new b41(frameLayout, szVar.H0).Q(R.raw.error, 36, of6.a0(null, null, 2131743519, str)).j();
                    break;
                }
                break;
            case 1:
                e eVar = (e) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    wq2.d(1, -j, eVar);
                    break;
                } else if (!TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                    b41.b0(eVar).g0(tL_error, false);
                    break;
                } else {
                    wq2.d(2, -j, eVar);
                    break;
                }
            case 2:
                wy4 wy4Var = (wy4) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                LongSparseArray longSparseArray = wy4Var.e;
                if (tL_StarGiftAuctionState != null) {
                    wy4Var.getMessagesController().i4(tL_StarGiftAuctionState.users, false);
                    wy4Var.getMessagesController().b4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool2 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool2)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        wy4Var.j(j2, new nac((Object) wy4Var, j2, (TLObject) tL_StarGiftAuctionState, (byte) 3));
                        break;
                    } else {
                        wy4Var.f(j2, tL_StarGiftAuctionState);
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.C1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    ol.d3(new kg2((Object) launchActivity, (Object) l, this.b, (byte) 26));
                    break;
                }
                break;
            default:
                yg7 yg7Var = (yg7) obj3;
                if (((TLRPC.Bool) obj) != null) {
                    yg7Var.d3(0, j, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ iz(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
