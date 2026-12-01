// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class uxc extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new uxc());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        vxc vxcVar = (vxc) view;
        hyc hycVar = vxcVar.y0;
        if (hycVar != null) {
            hycVar.h.remove(vxcVar);
        }
        ValueAnimator valueAnimator = vxcVar.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        vxcVar.z0 = 1.0f;
        vxcVar.E.setAlpha(1.0f);
        vxcVar.x0 = (TL_wallet.nftItem) fdcVar.H;
        vxcVar.y0 = (hyc) fdcVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = vxcVar.x0.gift;
        vxcVar.k(false, true, 0.0f);
        vxcVar.i(savedStarGift, true, false);
        hyc hycVar2 = vxcVar.y0;
        if (hycVar2 != null) {
            hycVar2.i(vxcVar);
        }
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        vxc vxcVar = new vxc(i, ysbVar, context);
        vxcVar.z0 = 1.0f;
        vxcVar.setStateListAnimator(null);
        vxcVar.setWillNotDraw(false);
        return vxcVar;
    }

    @Override // edc
    public final boolean e(fdc fdcVar, fdc fdcVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) fdcVar.H).address, ((TL_wallet.nftItem) fdcVar2.H).address);
    }

    @Override // edc
    public final boolean f() {
        return true;
    }
}
