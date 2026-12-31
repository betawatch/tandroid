// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class m1g implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m1g(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((o1g) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                m2g m2gVar = (m2g) obj;
                m2gVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m2gVar.invalidate();
                break;
            case 2:
                o2g o2gVar = (o2g) obj;
                Float f = (Float) valueAnimator.getAnimatedValue();
                o2gVar.w = f.floatValue();
                o2gVar.f.a(f);
                View view = o2gVar.a;
                view.setAlpha(1.0f - o2g.c(0.05f, 0.45f, o2gVar.w));
                view.setScaleX(1.0f - (o2gVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = o2gVar.b;
                editTextBoldCursor.setAlpha(o2g.c(0.3f, 0.9f, o2gVar.w));
                editTextBoldCursor.setTranslationX((1.0f - o2gVar.w) * c50.d(80.0f, o2gVar.getWidth(), 0));
                o2gVar.invalidate();
                break;
            case 3:
                ((e3g) obj).F0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                d3g d3gVar = (d3g) obj;
                d3gVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d3gVar.c();
                break;
            case 5:
                q3g q3gVar = (q3g) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF = q3gVar.n;
                RectF rectF2 = q3gVar.o;
                if (!q3gVar.s) {
                    q3gVar.e();
                    float interpolation = q3gVar.k.getInterpolation(Math.min(1.0f, floatValue * 2.0f));
                    s12 s12Var = q3gVar.a;
                    if (s12Var != null) {
                        s12Var.V0(interpolation);
                    } else {
                        q3gVar.c.setTranslationY(r5.getHeight() * interpolation);
                    }
                    if (q3gVar.p != null && !rectF2.isEmpty()) {
                        b1g pendingDiamond = q3gVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            b9f b9fVar = q3gVar.p;
                            TL_wallet.walletTransaction wallettransaction = q3gVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = b9fVar.c0;
                            if (wallettransaction2 != null && z8f.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF2.set(q3gVar.d(pendingDiamond));
                            }
                        }
                        float f2 = 1.0f - floatValue;
                        float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                        float min = Math.min(rectF.centerY(), rectF2.centerY()) - pm.M(150.0f);
                        float f3 = f2 * f2;
                        float f4 = f2 * 2.0f * floatValue;
                        float f5 = floatValue * floatValue;
                        float centerX2 = (rectF2.centerX() * f5) + (centerX * f4) + (rectF.centerX() * f3);
                        float centerY = (rectF2.centerY() * f5) + (f4 * min) + (rectF.centerY() * f3);
                        q3gVar.c(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue) + rectF.width());
                        if (floatValue < 0.92f) {
                            q3gVar.j.g(centerX2, centerY);
                        }
                        q3gVar.h.invalidate();
                        break;
                    }
                }
                break;
            case 6:
                j6g j6gVar = (j6g) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j6gVar.b0 = floatValue2;
                j6gVar.c0.setAlpha(floatValue2);
                j6gVar.invalidate();
                break;
            default:
                gv gvVar = (gv) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gvVar.e0 = floatValue3;
                gvVar.j(floatValue3);
                gvVar.f0.setAlpha(gvVar.e0);
                gvVar.V.setTranslationX(pm.M(56.0f) * gvVar.e0);
                gvVar.S.setTranslationX(pm.M(112.0f) * gvVar.e0);
                gvVar.invalidate();
                break;
        }
    }
}
