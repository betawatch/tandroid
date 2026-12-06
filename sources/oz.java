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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class oz implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oz(qh7 qh7Var, long j, sq0 sq0Var) {
        this.a = (byte) 4;
        this.c = qh7Var;
        this.b = j;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                yz yzVar = (yz) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = yzVar.b2;
                yzVar.R1.setLoading(false);
                yzVar.q2 = false;
                if (bool != null) {
                    boolean z = j > 0;
                    v31 v31Var = new v31(yzVar.getContext(), yzVar.H0);
                    v31Var.a.setImageResource(R.drawable.filled_gift_sell_24);
                    String M0 = fg6.M0(z ? 2131750261 : 2131750260, null);
                    TextView textView = v31Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(ul.o());
                    String a0 = fg6.a0(null, null, 2131750296, Integer.valueOf(yzVar.c2.d.gifts_per_round));
                    TextView textView2 = v31Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    yzVar.X0();
                    z31.f(frameLayout, v31Var, 2750).j();
                    x4b.v(yzVar.a, false).n(null, false, true);
                }
                if (str != null) {
                    yzVar.X0();
                    new h41(frameLayout, yzVar.H0).Q(R.raw.error, 36, fg6.a0(null, null, 2131743475, str)).j();
                    break;
                }
                break;
            case 1:
                e eVar = (e) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    br2.d(1, -j, eVar);
                    break;
                } else if (!TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                    h41.b0(eVar).g0(tL_error, false);
                    break;
                } else {
                    br2.d(2, -j, eVar);
                    break;
                }
            case 2:
                mz4 mz4Var = (mz4) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                LongSparseArray longSparseArray = mz4Var.e;
                if (tL_StarGiftAuctionState != null) {
                    mz4Var.getMessagesController().k4(tL_StarGiftAuctionState.users, false);
                    mz4Var.getMessagesController().d4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool2 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool2)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        mz4Var.j(j2, new hcc((Object) mz4Var, j2, (TLObject) tL_StarGiftAuctionState, (byte) 3));
                        break;
                    } else {
                        mz4Var.f(j2, tL_StarGiftAuctionState);
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.C1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    ul.e3(new pg2((Object) launchActivity, (Object) l, this.b, (byte) 26));
                    break;
                }
                break;
            default:
                qh7 qh7Var = (qh7) obj3;
                if (((TLRPC.Bool) obj) != null) {
                    qh7Var.e3(0, j, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ oz(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
