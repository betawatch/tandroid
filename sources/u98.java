// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u98 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new u98());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        v98 v98Var = (v98) view;
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) rfcVar.H;
        l15 l15Var = v98Var.h;
        h15 h15Var = v98Var.e;
        v98Var.a = savedStarGift.gift.id;
        v98Var.setPadding(0, 0, 0, 0);
        v98Var.c(savedStarGift.gift.getDocument(), savedStarGift.gift);
        v98Var.b = (TL_stars.starGiftAttributeBackdrop) o4b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        v98Var.c = (TL_stars.starGiftAttributePattern) o4b.i(savedStarGift.gift.attributes, TL_stars.starGiftAttributePattern.class);
        h15Var.d(v98Var.b);
        h15Var.e(v98Var.c);
        if (l15Var != null) {
            l15Var.setBackdrop(v98Var.b);
            String concat = "#".concat(ag6.E(savedStarGift.gift.num, ','));
            l15Var.b = concat;
            l15Var.a.h(9, concat, false);
        }
        v98Var.b(rfcVar.e, false);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new v98(hvbVar, context, true);
    }
}
