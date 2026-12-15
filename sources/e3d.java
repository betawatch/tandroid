// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class e3d extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new e3d());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        f3d f3dVar = (f3d) view;
        r3d r3dVar = f3dVar.z0;
        if (r3dVar != null) {
            r3dVar.h.remove(f3dVar);
        }
        ValueAnimator valueAnimator = f3dVar.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        f3dVar.A0 = 1.0f;
        f3dVar.E.setAlpha(1.0f);
        f3dVar.y0 = (TL_wallet.nftItem) kicVar.H;
        f3dVar.z0 = (r3d) kicVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = f3dVar.y0.gift;
        f3dVar.k(false, true, 0.0f);
        f3dVar.i(savedStarGift, true, false);
        r3d r3dVar2 = f3dVar.z0;
        if (r3dVar2 != null) {
            r3dVar2.i(f3dVar);
        }
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        f3d f3dVar = new f3d(i, cybVar, context);
        f3dVar.A0 = 1.0f;
        f3dVar.setStateListAnimator(null);
        f3dVar.setWillNotDraw(false);
        return f3dVar;
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) kicVar.H).address, ((TL_wallet.nftItem) kicVar2.H).address);
    }

    @Override // jic
    public final boolean f() {
        return true;
    }
}
