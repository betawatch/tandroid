// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class qwc extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new qwc());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        rwc rwcVar = (rwc) view;
        dxc dxcVar = rwcVar.y0;
        if (dxcVar != null) {
            dxcVar.h.remove(rwcVar);
        }
        ValueAnimator valueAnimator = rwcVar.B0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        rwcVar.z0 = 1.0f;
        rwcVar.E.setAlpha(1.0f);
        rwcVar.x0 = (TL_wallet.nftItem) accVar.H;
        rwcVar.y0 = (dxc) accVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = rwcVar.x0.gift;
        rwcVar.k(false, true, 0.0f);
        rwcVar.i(savedStarGift, true, false);
        dxc dxcVar2 = rwcVar.y0;
        if (dxcVar2 != null) {
            dxcVar2.i(rwcVar);
        }
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        rwc rwcVar = new rwc(i, trbVar, context);
        rwcVar.z0 = 1.0f;
        rwcVar.setStateListAnimator(null);
        rwcVar.setWillNotDraw(false);
        return rwcVar;
    }

    @Override // zbc
    public final boolean e(acc accVar, acc accVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) accVar.H).address, ((TL_wallet.nftItem) accVar2.H).address);
    }

    @Override // zbc
    public final boolean f() {
        return true;
    }
}
