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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jz(ah7 ah7Var, long j, nq0 nq0Var) {
        this.a = (byte) 4;
        this.c = ah7Var;
        this.b = j;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                tz tzVar = (tz) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = tzVar.b2;
                tzVar.R1.setLoading(false);
                tzVar.q2 = false;
                if (bool != null) {
                    boolean z = j > 0;
                    q31 q31Var = new q31(tzVar.getContext(), tzVar.H0);
                    q31Var.a.setImageResource(R.drawable.filled_gift_sell_24);
                    String M0 = qf6.M0(z ? 2131750260 : 2131750259, null);
                    TextView textView = q31Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(pl.o());
                    String a0 = qf6.a0(null, null, 2131750295, Integer.valueOf(tzVar.c2.d.gifts_per_round));
                    TextView textView2 = q31Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    tzVar.X0();
                    u31.f(frameLayout, q31Var, 2750).j();
                    c3b.v(tzVar.a, false).n(null, false, true);
                }
                if (str != null) {
                    tzVar.X0();
                    new c41(frameLayout, tzVar.H0).Q(R.raw.error, 36, qf6.a0(null, null, 2131743517, str)).j();
                    break;
                }
                break;
            case 1:
                e eVar = (e) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    xq2.d(1, -j, eVar);
                    break;
                } else if (!TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                    c41.b0(eVar).g0(tL_error, false);
                    break;
                } else {
                    xq2.d(2, -j, eVar);
                    break;
                }
            case 2:
                yy4 yy4Var = (yy4) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                LongSparseArray longSparseArray = yy4Var.e;
                if (tL_StarGiftAuctionState != null) {
                    yy4Var.getMessagesController().k4(tL_StarGiftAuctionState.users, false);
                    yy4Var.getMessagesController().d4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool2 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool2)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        yy4Var.j(j2, new oac((Object) yy4Var, j2, (TLObject) tL_StarGiftAuctionState, (byte) 3));
                        break;
                    } else {
                        yy4Var.f(j2, tL_StarGiftAuctionState);
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.C1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    pl.e3(new lg2((Object) launchActivity, (Object) l, this.b, (byte) 26));
                    break;
                }
                break;
            default:
                ah7 ah7Var = (ah7) obj3;
                if (((TLRPC.Bool) obj) != null) {
                    ah7Var.e3(0, j, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jz(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
