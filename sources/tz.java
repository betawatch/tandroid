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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tz(oj7 oj7Var, long j, yq0 yq0Var) {
        this.a = (byte) 4;
        this.c = oj7Var;
        this.b = j;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                e00 e00Var = (e00) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = e00Var.b2;
                e00Var.R1.setLoading(false);
                e00Var.q2 = false;
                if (bool != null) {
                    boolean z = j > 0;
                    a41 a41Var = new a41(e00Var.getContext(), e00Var.H0);
                    a41Var.a.setImageResource(R.drawable.filled_gift_sell_24);
                    String M0 = ki6.M0(z ? 2131750258 : 2131750257, null);
                    TextView textView = a41Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(bm.o());
                    String a0 = ki6.a0(null, null, 2131750293, Integer.valueOf(e00Var.c2.d.gifts_per_round));
                    TextView textView2 = a41Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    e00Var.X0();
                    e41.f(frameLayout, a41Var, 2750).j();
                    g7b.v(e00Var.a, false).n(null, false, true);
                }
                if (str != null) {
                    e00Var.X0();
                    new m41(frameLayout, e00Var.H0).Q(R.raw.error, 36, ki6.a0(null, null, 2131743436, str)).j();
                    break;
                }
                break;
            case 1:
                e eVar = (e) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    rr2.d(1, -j, eVar);
                    break;
                } else if (!TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                    m41.b0(eVar).g0(tL_error, false);
                    break;
                } else {
                    rr2.d(2, -j, eVar);
                    break;
                }
            case 2:
                h05 h05Var = (h05) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                LongSparseArray longSparseArray = h05Var.e;
                if (tL_StarGiftAuctionState != null) {
                    h05Var.getMessagesController().k4(tL_StarGiftAuctionState.users, false);
                    h05Var.getMessagesController().d4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool2 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool2)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        h05Var.j(j2, new zec((Object) h05Var, j2, (TLObject) tL_StarGiftAuctionState, (byte) 3));
                        break;
                    } else {
                        h05Var.f(j2, tL_StarGiftAuctionState);
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.D1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    bm.f3(new bh2((Object) launchActivity, (Object) l, this.b, (byte) 26));
                    break;
                }
                break;
            default:
                oj7 oj7Var = (oj7) obj3;
                if (((TLRPC.Bool) obj) != null) {
                    oj7Var.e3(0, j, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ tz(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
