// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u2d implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u2d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                z2d z2dVar = (z2d) obj;
                z2dVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z2dVar.c();
                break;
            case 1:
                m3d m3dVar = (m3d) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF = m3dVar.n;
                RectF rectF2 = m3dVar.o;
                if (!m3dVar.s) {
                    m3dVar.e();
                    float interpolation = m3dVar.k.getInterpolation(Math.min(1.0f, floatValue * 2.0f));
                    f32 f32Var = m3dVar.a;
                    if (f32Var != null) {
                        f32Var.V0(interpolation);
                    } else {
                        m3dVar.c.setTranslationY(r4.getHeight() * interpolation);
                    }
                    if (m3dVar.p != null && !rectF2.isEmpty()) {
                        v0d pendingDiamond = m3dVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            xac xacVar = m3dVar.p;
                            TL_wallet.walletTransaction wallettransaction = m3dVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = xacVar.W;
                            if (wallettransaction2 != null && vac.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF2.set(m3dVar.d(pendingDiamond));
                            }
                        }
                        float f = 1.0f - floatValue;
                        float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                        float min = Math.min(rectF.centerY(), rectF2.centerY()) - bm.M(150.0f);
                        float f2 = f * f;
                        float f3 = f * 2.0f * floatValue;
                        float f4 = floatValue * floatValue;
                        float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                        float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                        m3dVar.c(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue) + rectF.width());
                        if (floatValue < 0.92f) {
                            m3dVar.j.g(centerX2, centerY);
                        }
                        m3dVar.h.invalidate();
                        break;
                    }
                }
                break;
            case 2:
                k6d k6dVar = (k6d) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k6dVar.V = floatValue2;
                k6dVar.W.setAlpha(floatValue2);
                k6dVar.invalidate();
                break;
            default:
                tu tuVar = (tu) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tuVar.b0 = floatValue3;
                tuVar.j(floatValue3);
                tuVar.c0.setAlpha(tuVar.b0);
                tuVar.S.setTranslationX(bm.M(56.0f) * tuVar.b0);
                tuVar.P.setTranslationX(bm.M(112.0f) * tuVar.b0);
                tuVar.invalidate();
                break;
        }
    }
}
