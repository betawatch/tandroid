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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jz(ye7 ye7Var, long j, pq0 pq0Var) {
        this.a = (byte) 4;
        this.c = ye7Var;
        this.b = j;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                tz tzVar = (tz) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = tzVar.f2;
                tzVar.V1.setLoading(false);
                tzVar.u2 = false;
                if (bool != null) {
                    boolean z = j > 0;
                    r31 r31Var = new r31(tzVar.getContext(), tzVar.J0);
                    r31Var.a.setImageResource(R.drawable.filled_gift_sell_24);
                    String M0 = nd6.M0(z ? 2131750236 : 2131750235, null);
                    TextView textView = r31Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(hm.o());
                    String a0 = nd6.a0(null, null, 2131750271, Integer.valueOf(tzVar.g2.d.gifts_per_round));
                    TextView textView2 = r31Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    tzVar.d1();
                    v31.f(frameLayout, r31Var, 2750).j();
                    e0b.v(tzVar.a, false).n(null, false, true);
                }
                if (str != null) {
                    tzVar.d1();
                    new d41(frameLayout, tzVar.J0).Q(R.raw.error, 36, nd6.a0(null, null, 2131743501, str)).j();
                    break;
                }
                break;
            case 1:
                e eVar = (e) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    mq2.d(1, -j, eVar);
                    break;
                } else if (!TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                    d41.b0(eVar).g0(tL_error, false);
                    break;
                } else {
                    mq2.d(2, -j, eVar);
                    break;
                }
            case 2:
                gx4 gx4Var = (gx4) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                LongSparseArray longSparseArray = gx4Var.e;
                if (tL_StarGiftAuctionState != null) {
                    gx4Var.getMessagesController().k4(tL_StarGiftAuctionState.users, false);
                    gx4Var.getMessagesController().d4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool2 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool2)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        gx4Var.j(j2, new q7c((Object) gx4Var, j2, (TLObject) tL_StarGiftAuctionState, (byte) 3));
                        break;
                    } else {
                        gx4Var.f(j2, tL_StarGiftAuctionState);
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.C1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    hm.c3(new ag2((Object) launchActivity, (Object) l, this.b, (byte) 26));
                    break;
                }
                break;
            default:
                ye7 ye7Var = (ye7) obj3;
                if (((TLRPC.Bool) obj) != null) {
                    ye7Var.f3(0, j, true);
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
