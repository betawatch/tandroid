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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sz(li7 li7Var, long j, yq0 yq0Var) {
        this.a = (byte) 4;
        this.c = li7Var;
        this.b = j;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                d00 d00Var = (d00) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = d00Var.b2;
                d00Var.R1.setLoading(false);
                d00Var.q2 = false;
                if (bool != null) {
                    boolean z = j > 0;
                    a41 a41Var = new a41(d00Var.getContext(), d00Var.H0);
                    a41Var.a.setImageResource(R.drawable.filled_gift_sell_24);
                    String M0 = jh6.M0(z ? 2131750262 : 2131750261, null);
                    TextView textView = a41Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(am.o());
                    String a0 = jh6.a0(null, null, 2131750297, Integer.valueOf(d00Var.c2.d.gifts_per_round));
                    TextView textView2 = a41Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    d00Var.X0();
                    e41.f(frameLayout, a41Var, 2750).j();
                    o5b.v(d00Var.a, false).n(null, false, true);
                }
                if (str != null) {
                    d00Var.X0();
                    new m41(frameLayout, d00Var.H0).Q(R.raw.error, 36, jh6.a0(null, null, 2131743452, str)).j();
                    break;
                }
                break;
            case 1:
                e eVar = (e) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    fr2.d(1, -j, eVar);
                    break;
                } else if (!TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                    m41.b0(eVar).g0(tL_error, false);
                    break;
                } else {
                    fr2.d(2, -j, eVar);
                    break;
                }
            case 2:
                oz4 oz4Var = (oz4) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                LongSparseArray longSparseArray = oz4Var.e;
                if (tL_StarGiftAuctionState != null) {
                    oz4Var.getMessagesController().k4(tL_StarGiftAuctionState.users, false);
                    oz4Var.getMessagesController().d4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool2 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool2)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        oz4Var.j(j2, new vcc((Object) oz4Var, j2, (TLObject) tL_StarGiftAuctionState, (byte) 3));
                        break;
                    } else {
                        oz4Var.f(j2, tL_StarGiftAuctionState);
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.D1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    am.f3(new sg2((Object) launchActivity, (Object) l, this.b, (byte) 26));
                    break;
                }
                break;
            default:
                li7 li7Var = (li7) obj3;
                if (((TLRPC.Bool) obj) != null) {
                    li7Var.e3(0, j, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ sz(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
