// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class g1d extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new g1d());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        h1d h1dVar = (h1d) view;
        t1d t1dVar = h1dVar.z0;
        if (t1dVar != null) {
            t1dVar.h.remove(h1dVar);
        }
        ValueAnimator valueAnimator = h1dVar.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        h1dVar.A0 = 1.0f;
        h1dVar.E.setAlpha(1.0f);
        h1dVar.y0 = (TL_wallet.nftItem) sgcVar.H;
        h1dVar.z0 = (t1d) sgcVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = h1dVar.y0.gift;
        h1dVar.k(false, true, 0.0f);
        h1dVar.i(savedStarGift, true, false);
        t1d t1dVar2 = h1dVar.z0;
        if (t1dVar2 != null) {
            t1dVar2.i(h1dVar);
        }
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        h1d h1dVar = new h1d(i, iwbVar, context);
        h1dVar.A0 = 1.0f;
        h1dVar.setStateListAnimator(null);
        h1dVar.setWillNotDraw(false);
        return h1dVar;
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) sgcVar.H).address, ((TL_wallet.nftItem) sgcVar2.H).address);
    }

    @Override // rgc
    public final boolean f() {
        return true;
    }
}
