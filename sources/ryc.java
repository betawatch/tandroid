// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class ryc extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new ryc());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        syc sycVar = (syc) view;
        ezc ezcVar = sycVar.y0;
        if (ezcVar != null) {
            ezcVar.h.remove(sycVar);
        }
        ValueAnimator valueAnimator = sycVar.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        sycVar.z0 = 1.0f;
        sycVar.E.setAlpha(1.0f);
        sycVar.x0 = (TL_wallet.nftItem) cecVar.H;
        sycVar.y0 = (ezc) cecVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = sycVar.x0.gift;
        sycVar.k(false, true, 0.0f);
        sycVar.i(savedStarGift, true, false);
        ezc ezcVar2 = sycVar.y0;
        if (ezcVar2 != null) {
            ezcVar2.i(sycVar);
        }
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        syc sycVar = new syc(i, stbVar, context);
        sycVar.z0 = 1.0f;
        sycVar.setStateListAnimator(null);
        sycVar.setWillNotDraw(false);
        return sycVar;
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) cecVar.H).address, ((TL_wallet.nftItem) cecVar2.H).address);
    }

    @Override // bec
    public final boolean f() {
        return true;
    }
}
