// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cj8 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new cj8());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        dj8 dj8Var = (dj8) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) zaeVar.H;
        r85 r85Var = dj8Var.h;
        n85 n85Var = dj8Var.e;
        dj8Var.a = savedStarGift.gift.id;
        dj8Var.setPadding(0, 0, 0, 0);
        dj8Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        dj8Var.b = (TL_stars.starGiftAttributeBackdrop) tfb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        dj8Var.c = (TL_stars.starGiftAttributePattern) tfb.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        n85Var.d(dj8Var.b);
        n85Var.e(dj8Var.c);
        if (r85Var != null) {
            r85Var.setBackdrop(dj8Var.b);
            String concat = "#".concat(oo6.E(savedStarGift.gift.num, ','));
            r85Var.b = concat;
            r85Var.a.h(9, concat, false);
        }
        dj8Var.b(zaeVar.e, false);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new dj8(bqdVar, context, true);
    }
}
