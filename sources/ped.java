// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ped extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new ped());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        qed qedVar = (qed) view;
        dfd dfdVar = qedVar.C0;
        if (dfdVar != null) {
            dfdVar.h.remove(qedVar);
        }
        ValueAnimator valueAnimator = qedVar.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        qedVar.D0 = 1.0f;
        qedVar.H.setAlpha(1.0f);
        qedVar.B0 = (TL_wallet.nftItem) yrcVar.H;
        qedVar.C0 = (dfd) yrcVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = qedVar.B0.gift;
        qedVar.k(false, true, 0.0f);
        qedVar.i(savedStarGift, true, false);
        dfd dfdVar2 = qedVar.C0;
        if (dfdVar2 != null) {
            dfdVar2.i(qedVar);
        }
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        qed qedVar = new qed(i, z6cVar, context);
        qedVar.D0 = 1.0f;
        qedVar.setStateListAnimator(null);
        qedVar.setWillNotDraw(false);
        return qedVar;
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) yrcVar.H).address, ((TL_wallet.nftItem) yrcVar2.H).address);
    }

    @Override // xrc
    public final boolean f() {
        return true;
    }
}
