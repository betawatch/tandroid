// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n5 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new n5());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        o5 o5Var = (o5) view;
        c55 c55Var = (c55) zaeVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) zaeVar.H;
        View.OnClickListener onClickListener = zaeVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new ao(c55Var.c, fqd.m2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) oo6.a0(null, null, 2131750189, c55Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new wae(an.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) xhb.j1(false, "⭐️".concat(oo6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = oo6.a0(null, null, 2131750188, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        nld nldVar = new nld(o5Var.getContext(), o5Var.a);
        nldVar.b(spannableStringBuilder).setFilled(true);
        nldVar.o(oo6.M0(2131750191, null), o5Var.b, cm3.n(tL_StarGiftAuctionAcquiredGift.peer), new zi2(o5Var, onClickListener, (byte) 17));
        nldVar.h(tL_StarGiftAuctionAcquiredGift.date, oo6.M0(2131750195, null));
        nldVar.f(oo6.M0(2131750196, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(nldVar, hyg.c(-2.0f, -1));
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
