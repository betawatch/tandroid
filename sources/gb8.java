// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gb8 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new gb8());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        hb8 hb8Var = (hb8) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) sgcVar.H;
        v25 v25Var = hb8Var.h;
        r25 r25Var = hb8Var.e;
        hb8Var.a = savedStarGift.gift.id;
        hb8Var.setPadding(0, 0, 0, 0);
        hb8Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        hb8Var.b = (TL_stars.starGiftAttributeBackdrop) s5b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        hb8Var.c = (TL_stars.starGiftAttributePattern) s5b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        r25Var.e(hb8Var.b);
        r25Var.f(hb8Var.c);
        if (v25Var != null) {
            v25Var.setBackdrop(hb8Var.b);
            String concat = "#".concat(kh6.E(savedStarGift.gift.num, ','));
            v25Var.b = concat;
            v25Var.a.h(9, concat, false);
        }
        hb8Var.b(sgcVar.e, false);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new hb8(iwbVar, context, true);
    }
}
