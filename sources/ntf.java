// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ntf extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new ntf());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        otf otfVar = (otf) view;
        auf aufVar = otfVar.C0;
        if (aufVar != null) {
            aufVar.h.remove(otfVar);
        }
        ValueAnimator valueAnimator = otfVar.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        otfVar.D0 = 1.0f;
        otfVar.H.setAlpha(1.0f);
        otfVar.B0 = (TL_wallet.nftItem) v6fVar.H;
        otfVar.C0 = (auf) v6fVar.I;
        woc wocVar = new woc();
        wocVar.gift = otfVar.B0.gift;
        otfVar.k(false, true, 0.0f);
        otfVar.i(wocVar, true, false);
        auf aufVar2 = otfVar.C0;
        if (aufVar2 != null) {
            aufVar2.i(otfVar);
        }
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        otf otfVar = new otf(i, uleVar, context);
        otfVar.D0 = 1.0f;
        otfVar.setStateListAnimator(null);
        otfVar.setWillNotDraw(false);
        return otfVar;
    }

    @Override // u6f
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) v6fVar.H).address, ((TL_wallet.nftItem) v6fVar2.H).address);
    }

    @Override // u6f
    public final boolean f() {
        return true;
    }
}
