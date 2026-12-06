// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class n0d extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new n0d());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        o0d o0dVar = (o0d) view;
        a1d a1dVar = o0dVar.z0;
        if (a1dVar != null) {
            a1dVar.h.remove(o0dVar);
        }
        ValueAnimator valueAnimator = o0dVar.C0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        o0dVar.A0 = 1.0f;
        o0dVar.E.setAlpha(1.0f);
        o0dVar.y0 = (TL_wallet.nftItem) yfcVar.H;
        o0dVar.z0 = (a1d) yfcVar.I;
        TL_stars.SavedStarGift savedStarGift = new TL_stars.SavedStarGift();
        savedStarGift.gift = o0dVar.y0.gift;
        o0dVar.k(false, true, 0.0f);
        o0dVar.i(savedStarGift, true, false);
        a1d a1dVar2 = o0dVar.z0;
        if (a1dVar2 != null) {
            a1dVar2.i(o0dVar);
        }
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        o0d o0dVar = new o0d(i, nvbVar, context);
        o0dVar.A0 = 1.0f;
        o0dVar.setStateListAnimator(null);
        o0dVar.setWillNotDraw(false);
        return o0dVar;
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return TextUtils.equals(((TL_wallet.nftItem) yfcVar.H).address, ((TL_wallet.nftItem) yfcVar2.H).address);
    }

    @Override // xfc
    public final boolean f() {
        return true;
    }
}
