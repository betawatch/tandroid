// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class tpf extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new tpf());
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        upf upfVar = (upf) view;
        hqf hqfVar = upfVar.C0;
        if (hqfVar != null) {
            hqfVar.h.remove(upfVar);
        }
        ValueAnimator valueAnimator = upfVar.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        upfVar.D0 = 1.0f;
        upfVar.H.setAlpha(1.0f);
        upfVar.B0 = (TL_wallet.nftItem) d3fVar.H;
        upfVar.C0 = (hqf) d3fVar.I;
        emc emcVar = new emc();
        emcVar.gift = upfVar.B0.gift;
        upfVar.k(false, true, 0.0f);
        upfVar.i(emcVar, true, false);
        hqf hqfVar2 = upfVar.C0;
        if (hqfVar2 != null) {
            hqfVar2.i(upfVar);
        }
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        upf upfVar = new upf(i, wieVar, context);
        upfVar.D0 = 1.0f;
        upfVar.setStateListAnimator(null);
        upfVar.setWillNotDraw(false);
        return upfVar;
    }

    @Override // c3f
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) d3fVar.H).address, ((TL_wallet.nftItem) d3fVar2.H).address);
    }

    @Override // c3f
    public final boolean f() {
        return true;
    }
}
