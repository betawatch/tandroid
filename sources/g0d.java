// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class g0d extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new g0d());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        h0d h0dVar = (h0d) view;
        t0d t0dVar = h0dVar.y0;
        if (t0dVar != null) {
            t0dVar.h.remove(h0dVar);
        }
        ValueAnimator valueAnimator = h0dVar.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        h0dVar.z0 = 1.0f;
        h0dVar.E.setAlpha(1.0f);
        h0dVar.x0 = (TL_wallet.nftItem) rfcVar.H;
        h0dVar.y0 = (t0d) rfcVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = h0dVar.x0.gift;
        h0dVar.k(false, true, 0.0f);
        h0dVar.i(savedStarGift, true, false);
        t0d t0dVar2 = h0dVar.y0;
        if (t0dVar2 != null) {
            t0dVar2.i(h0dVar);
        }
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        h0d h0dVar = new h0d(i, hvbVar, context);
        h0dVar.z0 = 1.0f;
        h0dVar.setStateListAnimator(null);
        h0dVar.setWillNotDraw(false);
        return h0dVar;
    }

    @Override // qfc
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) rfcVar.H).address, ((TL_wallet.nftItem) rfcVar2.H).address);
    }

    @Override // qfc
    public final boolean f() {
        return true;
    }
}
