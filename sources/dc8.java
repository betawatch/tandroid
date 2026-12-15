// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dc8 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new dc8());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        ec8 ec8Var = (ec8) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) iicVar.H;
        l35 l35Var = ec8Var.h;
        h35 h35Var = ec8Var.e;
        ec8Var.a = savedStarGift.gift.id;
        ec8Var.setPadding(0, 0, 0, 0);
        ec8Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        ec8Var.b = (TL_stars.starGiftAttributeBackdrop) e7b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        ec8Var.c = (TL_stars.starGiftAttributePattern) e7b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        h35Var.e(ec8Var.b);
        h35Var.f(ec8Var.c);
        if (l35Var != null) {
            l35Var.setBackdrop(ec8Var.b);
            String concat = "#".concat(ii6.E(savedStarGift.gift.num, ','));
            l35Var.b = concat;
            l35Var.a.h(9, concat, false);
        }
        ec8Var.b(iicVar.e, false);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new ec8(aybVar, context, true);
    }
}
