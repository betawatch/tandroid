// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class sxe extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new sxe());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        txe txeVar = (txe) view;
        gye gyeVar = txeVar.C0;
        if (gyeVar != null) {
            gyeVar.h.remove(txeVar);
        }
        ValueAnimator valueAnimator = txeVar.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        txeVar.D0 = 1.0f;
        txeVar.H.setAlpha(1.0f);
        txeVar.B0 = (TL_wallet.nftItem) zaeVar.H;
        txeVar.C0 = (gye) zaeVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = txeVar.B0.gift;
        txeVar.k(false, true, 0.0f);
        txeVar.i(savedStarGift, true, false);
        gye gyeVar2 = txeVar.C0;
        if (gyeVar2 != null) {
            gyeVar2.i(txeVar);
        }
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        txe txeVar = new txe(i, bqdVar, context);
        txeVar.D0 = 1.0f;
        txeVar.setStateListAnimator(null);
        txeVar.setWillNotDraw(false);
        return txeVar;
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) zaeVar.H).address, ((TL_wallet.nftItem) zaeVar2.H).address);
    }

    @Override // yae
    public final boolean f() {
        return true;
    }
}
