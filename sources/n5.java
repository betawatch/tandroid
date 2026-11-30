// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class n5 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new n5());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        o5 o5Var = (o5) view;
        hw4 hw4Var = (hw4) tacVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) tacVar.H;
        View.OnClickListener onClickListener = tacVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new gm(hw4Var.c, pqb.s2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) sc6.a0(null, null, 2131750262, hw4Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new qac(gl.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) b2b.a1(false, "⭐️".concat(sc6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = sc6.a0(null, null, 2131750261, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        xlb xlbVar = new xlb(o5Var.getContext(), o5Var.a);
        xlbVar.b(spannableStringBuilder).setFilled(true);
        xlbVar.o(sc6.M0(2131750264, null), o5Var.b, fg3.n(tL_StarGiftAuctionAcquiredGift.peer), new ef2(o5Var, onClickListener, (byte) 17));
        xlbVar.h(tL_StarGiftAuctionAcquiredGift.date, sc6.M0(2131750268, null));
        xlbVar.f(sc6.M0(2131750269, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(xlbVar, que.c(-2.0f, -1));
    }

    @Override // sac
    public final boolean f() {
        return false;
    }
}
