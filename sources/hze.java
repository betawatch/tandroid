// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class hze extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new hze());
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ize izeVar = (ize) view;
        uze uzeVar = izeVar.C0;
        if (uzeVar != null) {
            uzeVar.h.remove(izeVar);
        }
        ValueAnimator valueAnimator = izeVar.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        izeVar.D0 = 1.0f;
        izeVar.H.setAlpha(1.0f);
        izeVar.B0 = (TL_wallet.nftItem) lceVar.H;
        izeVar.C0 = (uze) lceVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = izeVar.B0.gift;
        izeVar.k(false, true, 0.0f);
        izeVar.i(savedStarGift, true, false);
        uze uzeVar2 = izeVar.C0;
        if (uzeVar2 != null) {
            uzeVar2.i(izeVar);
        }
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        ize izeVar = new ize(i, krdVar, context);
        izeVar.D0 = 1.0f;
        izeVar.setStateListAnimator(null);
        izeVar.setWillNotDraw(false);
        return izeVar;
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) lceVar.H).address, ((TL_wallet.nftItem) lceVar2.H).address);
    }

    @Override // kce
    public final boolean f() {
        return true;
    }
}
