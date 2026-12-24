// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jk8 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new jk8());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        kk8 kk8Var = (kk8) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) htcVar.H;
        x85 x85Var = kk8Var.h;
        t85 t85Var = kk8Var.e;
        kk8Var.a = savedStarGift.gift.id;
        kk8Var.setPadding(0, 0, 0, 0);
        kk8Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        kk8Var.b = (TL_stars.starGiftAttributeBackdrop) ygb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        kk8Var.c = (TL_stars.starGiftAttributePattern) ygb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        t85Var.d(kk8Var.b);
        t85Var.e(kk8Var.c);
        if (x85Var != null) {
            x85Var.setBackdrop(kk8Var.b);
            String concat = "#".concat(xo6.E(savedStarGift.gift.num, ','));
            x85Var.b = concat;
            x85Var.a.h(9, concat, false);
        }
        kk8Var.b(htcVar.e, false);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new kk8(h8cVar, context, true);
    }
}
