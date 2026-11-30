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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jy(ef7 ef7Var, long j, pp0 pp0Var) {
        this.a = (byte) 4;
        this.c = ef7Var;
        this.b = j;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ty tyVar = (ty) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = tyVar.f2;
                tyVar.V1.setLoading(false);
                tyVar.u2 = false;
                if (bool != null) {
                    boolean z = j > 0;
                    s21 s21Var = new s21(tyVar.getContext(), tyVar.J0);
                    s21Var.a.setImageResource(R.drawable.filled_gift_sell_24);
                    String M0 = xd6.M0(z ? 2131750260 : 2131750259, null);
                    TextView textView = s21Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(hl.o());
                    String a0 = xd6.a0(null, null, 2131750295, Integer.valueOf(tyVar.g2.d.gifts_per_round));
                    TextView textView2 = s21Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    tyVar.d1();
                    w21.f(frameLayout, s21Var, 2750).j();
                    e1b.v(tyVar.a, false).n(null, false, true);
                }
                if (str != null) {
                    tyVar.d1();
                    new e31(frameLayout, tyVar.J0).Q(R.raw.error, 36, xd6.a0(null, null, 2131743525, str)).j();
                    break;
                }
                break;
            case 1:
                e eVar = (e) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    qp2.d(1, -j, eVar);
                    break;
                } else if (!TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                    e31.b0(eVar).g0(tL_error, false);
                    break;
                } else {
                    qp2.d(2, -j, eVar);
                    break;
                }
            case 2:
                gx4 gx4Var = (gx4) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                LongSparseArray longSparseArray = gx4Var.e;
                if (tL_StarGiftAuctionState != null) {
                    gx4Var.getMessagesController().j4(tL_StarGiftAuctionState.users, false);
                    gx4Var.getMessagesController().c4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool2 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool2)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        gx4Var.j(j2, new n8c((Object) gx4Var, j2, (TLObject) tL_StarGiftAuctionState, (byte) 3));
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
                    hl.d3(new ef2((Object) launchActivity, (Object) l, this.b, (byte) 26));
                    break;
                }
                break;
            default:
                ef7 ef7Var = (ef7) obj3;
                if (((TLRPC.Bool) obj) != null) {
                    ef7Var.e3(0, j, true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jy(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
