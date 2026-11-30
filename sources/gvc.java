// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class gvc extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new gvc());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        hvc hvcVar = (hvc) view;
        tvc tvcVar = hvcVar.y0;
        if (tvcVar != null) {
            tvcVar.h.remove(hvcVar);
        }
        ValueAnimator valueAnimator = hvcVar.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        hvcVar.z0 = 1.0f;
        hvcVar.E.setAlpha(1.0f);
        hvcVar.x0 = (TL_wallet.nftItem) tacVar.H;
        hvcVar.y0 = (tvc) tacVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = hvcVar.x0.gift;
        hvcVar.k(false, true, 0.0f);
        hvcVar.i(savedStarGift, true, false);
        tvc tvcVar2 = hvcVar.y0;
        if (tvcVar2 != null) {
            tvcVar2.i(hvcVar);
        }
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        hvc hvcVar = new hvc(i, kqbVar, context);
        hvcVar.z0 = 1.0f;
        hvcVar.setStateListAnimator(null);
        hvcVar.setWillNotDraw(false);
        return hvcVar;
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) tacVar.H).address, ((TL_wallet.nftItem) tacVar2.H).address);
    }

    @Override // sac
    public final boolean f() {
        return true;
    }
}
