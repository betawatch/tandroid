// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class qyc extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new qyc());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ryc rycVar = (ryc) view;
        dzc dzcVar = rycVar.y0;
        if (dzcVar != null) {
            dzcVar.h.remove(rycVar);
        }
        ValueAnimator valueAnimator = rycVar.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        rycVar.z0 = 1.0f;
        rycVar.E.setAlpha(1.0f);
        rycVar.x0 = (TL_wallet.nftItem) becVar.H;
        rycVar.y0 = (dzc) becVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = rycVar.x0.gift;
        rycVar.k(false, true, 0.0f);
        rycVar.i(savedStarGift, true, false);
        dzc dzcVar2 = rycVar.y0;
        if (dzcVar2 != null) {
            dzcVar2.i(rycVar);
        }
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        ryc rycVar = new ryc(i, rtbVar, context);
        rycVar.z0 = 1.0f;
        rycVar.setStateListAnimator(null);
        rycVar.setWillNotDraw(false);
        return rycVar;
    }

    @Override // aec
    public final boolean e(bec becVar, bec becVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) becVar.H).address, ((TL_wallet.nftItem) becVar2.H).address);
    }

    @Override // aec
    public final boolean f() {
        return true;
    }
}
