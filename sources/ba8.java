// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ba8 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new ba8());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ca8 ca8Var = (ca8) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) yfcVar.H;
        r15 r15Var = ca8Var.h;
        n15 n15Var = ca8Var.e;
        ca8Var.a = savedStarGift.gift.id;
        ca8Var.setPadding(0, 0, 0, 0);
        ca8Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        ca8Var.b = (TL_stars.starGiftAttributeBackdrop) x4b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        ca8Var.c = (TL_stars.starGiftAttributePattern) x4b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        n15Var.e(ca8Var.b);
        n15Var.f(ca8Var.c);
        if (r15Var != null) {
            r15Var.setBackdrop(ca8Var.b);
            String concat = "#".concat(fg6.E(savedStarGift.gift.num, ','));
            r15Var.b = concat;
            r15Var.a.h(9, concat, false);
        }
        ca8Var.b(yfcVar.e, false);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new ca8(nvbVar, context, true);
    }
}
