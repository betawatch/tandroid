// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class a3d extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new a3d());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        b3d b3dVar = (b3d) view;
        n3d n3dVar = b3dVar.z0;
        if (n3dVar != null) {
            n3dVar.h.remove(b3dVar);
        }
        ValueAnimator valueAnimator = b3dVar.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        b3dVar.A0 = 1.0f;
        b3dVar.E.setAlpha(1.0f);
        b3dVar.y0 = (TL_wallet.nftItem) gicVar.H;
        b3dVar.z0 = (n3d) gicVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = b3dVar.y0.gift;
        b3dVar.k(false, true, 0.0f);
        b3dVar.i(savedStarGift, true, false);
        n3d n3dVar2 = b3dVar.z0;
        if (n3dVar2 != null) {
            n3dVar2.i(b3dVar);
        }
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        b3d b3dVar = new b3d(i, yxbVar, context);
        b3dVar.A0 = 1.0f;
        b3dVar.setStateListAnimator(null);
        b3dVar.setWillNotDraw(false);
        return b3dVar;
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) gicVar.H).address, ((TL_wallet.nftItem) gicVar2.H).address);
    }

    @Override // fic
    public final boolean f() {
        return true;
    }
}
