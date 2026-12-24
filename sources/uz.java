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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uz(pk7 pk7Var, long j, wq0 wq0Var) {
        this.a = (byte) 4;
        this.c = pk7Var;
        this.b = j;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                f00 f00Var = (f00) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = f00Var.b2;
                f00Var.R1.setLoading(false);
                f00Var.q2 = false;
                if (bool != null) {
                    boolean z = j > 0;
                    x31 x31Var = new x31(f00Var.getContext(), f00Var.H0);
                    x31Var.a.setImageResource(R.drawable.filled_gift_sell_24);
                    String M0 = wi6.M0(z ? 2131750221 : 2131750220, null);
                    TextView textView = x31Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(bm.o());
                    String a0 = wi6.a0(null, null, 2131750256, Integer.valueOf(f00Var.c2.d.gifts_per_round));
                    TextView textView2 = x31Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    f00Var.Y0();
                    b41.f(frameLayout, x31Var, 2750).j();
                    a9b.v(f00Var.a, false).n(null, false, true);
                }
                if (str != null) {
                    f00Var.Y0();
                    new j41(frameLayout, f00Var.H0).Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, str)).j();
                    break;
                }
                break;
            case 1:
                e eVar = (e) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    pr2.d(1, -j, eVar);
                    break;
                } else if (!TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                    j41.b0(eVar).g0(tL_error, false);
                    break;
                } else {
                    pr2.d(2, -j, eVar);
                    break;
                }
            case 2:
                l05 l05Var = (l05) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                LongSparseArray longSparseArray = l05Var.e;
                if (tL_StarGiftAuctionState != null) {
                    l05Var.getMessagesController().m4(tL_StarGiftAuctionState.users, false);
                    l05Var.getMessagesController().f4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool2 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool2)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        l05Var.j(j2, new ohc((Object) l05Var, j2, (TLObject) tL_StarGiftAuctionState, (byte) 3));
                        break;
                    } else {
                        l05Var.f(j2, tL_StarGiftAuctionState);
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.G1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    bm.g3(new bh2((Object) launchActivity, (Object) l, this.b, (byte) 26));
                    break;
                }
                break;
            default:
                pk7 pk7Var = (pk7) obj3;
                if (((TLRPC.Bool) obj) != null) {
                    pk7Var.g3(0, j, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ uz(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
