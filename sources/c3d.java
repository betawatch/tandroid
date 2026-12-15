// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class c3d extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new c3d());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        d3d d3dVar = (d3d) view;
        p3d p3dVar = d3dVar.z0;
        if (p3dVar != null) {
            p3dVar.h.remove(d3dVar);
        }
        ValueAnimator valueAnimator = d3dVar.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        d3dVar.A0 = 1.0f;
        d3dVar.E.setAlpha(1.0f);
        d3dVar.y0 = (TL_wallet.nftItem) iicVar.H;
        d3dVar.z0 = (p3d) iicVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = d3dVar.y0.gift;
        d3dVar.k(false, true, 0.0f);
        d3dVar.i(savedStarGift, true, false);
        p3d p3dVar2 = d3dVar.z0;
        if (p3dVar2 != null) {
            p3dVar2.i(d3dVar);
        }
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        d3d d3dVar = new d3d(i, aybVar, context);
        d3dVar.A0 = 1.0f;
        d3dVar.setStateListAnimator(null);
        d3dVar.setWillNotDraw(false);
        return d3dVar;
    }

    @Override // hic
    public final boolean e(iic iicVar, iic iicVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) iicVar.H).address, ((TL_wallet.nftItem) iicVar2.H).address);
    }

    @Override // hic
    public final boolean f() {
        return true;
    }
}
