// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class n5 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new n5());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        o5 o5Var = (o5) view;
        cx4 cx4Var = (cx4) accVar.I;
        TL_stars.TL_StarGiftAuctionAcquiredGift tL_StarGiftAuctionAcquiredGift = (TL_stars.TL_StarGiftAuctionAcquiredGift) accVar.H;
        View.OnClickListener onClickListener = accVar.E;
        int i = o5.c;
        o5Var.removeAllViews();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
        spannableStringBuilder.setSpan(new hm(cx4Var.c, xrb.s2.getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ');
        spannableStringBuilder.append((CharSequence) xd6.a0(null, null, 2131750262, cx4Var.d.title, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.gift_num), Integer.valueOf(tL_StarGiftAuctionAcquiredGift.round)));
        spannableStringBuilder.setSpan(new xbc(hl.o()), 0, spannableStringBuilder.length(), 33);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) h3b.a1(false, "⭐️".concat(xd6.E(tL_StarGiftAuctionAcquiredGift.bid_amount, ',')), 0.75f, null));
        String a0 = xd6.a0(null, null, 2131750261, Integer.valueOf(tL_StarGiftAuctionAcquiredGift.pos));
        fnb fnbVar = new fnb(o5Var.getContext(), o5Var.a);
        fnbVar.b(spannableStringBuilder).setFilled(true);
        fnbVar.o(xd6.M0(2131750264, null), o5Var.b, ig3.n(tL_StarGiftAuctionAcquiredGift.peer), new ff2(o5Var, onClickListener, (byte) 17));
        fnbVar.h(tL_StarGiftAuctionAcquiredGift.date, xd6.M0(2131750268, null));
        fnbVar.f(xd6.M0(2131750269, null), spannableStringBuilder2, a0, null, null);
        o5Var.addView(fnbVar, rwe.c(-2.0f, -1));
    }

    @Override // zbc
    public final boolean f() {
        return false;
    }
}
