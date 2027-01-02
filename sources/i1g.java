// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class i1g implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i1g(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((k1g) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                j2g j2gVar = (j2g) obj;
                j2gVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j2gVar.invalidate();
                break;
            case 2:
                l2g l2gVar = (l2g) obj;
                Float f = (Float) valueAnimator.getAnimatedValue();
                l2gVar.w = f.floatValue();
                l2gVar.f.a(f);
                View view = l2gVar.a;
                view.setAlpha(1.0f - l2g.c(0.05f, 0.45f, l2gVar.w));
                view.setScaleX(1.0f - (l2gVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = l2gVar.b;
                editTextBoldCursor.setAlpha(l2g.c(0.3f, 0.9f, l2gVar.w));
                editTextBoldCursor.setTranslationX((1.0f - l2gVar.w) * b50.d(80.0f, l2gVar.getWidth(), 0));
                l2gVar.invalidate();
                break;
            case 3:
                ((b3g) obj).G0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                a3g a3gVar = (a3g) obj;
                a3gVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a3gVar.c();
                break;
            case 5:
                n3g n3gVar = (n3g) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF = n3gVar.n;
                RectF rectF2 = n3gVar.o;
                if (!n3gVar.s) {
                    n3gVar.e();
                    float interpolation = n3gVar.k.getInterpolation(Math.min(1.0f, floatValue * 2.0f));
                    f12 f12Var = n3gVar.a;
                    if (f12Var != null) {
                        f12Var.V0(interpolation);
                    } else {
                        n3gVar.c.setTranslationY(r5.getHeight() * interpolation);
                    }
                    if (n3gVar.p != null && !rectF2.isEmpty()) {
                        x0g pendingDiamond = n3gVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            c9f c9fVar = n3gVar.p;
                            TL_wallet.walletTransaction wallettransaction = n3gVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = c9fVar.c0;
                            if (wallettransaction2 != null && a9f.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF2.set(n3gVar.d(pendingDiamond));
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
                        n3gVar.c(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue) + rectF.width());
                        if (floatValue < 0.92f) {
                            n3gVar.j.g(centerX2, centerY);
                        }
                        n3gVar.h.invalidate();
                        break;
                    }
                }
                break;
            case 6:
                f6g f6gVar = (f6g) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f6gVar.b0 = floatValue2;
                f6gVar.c0.setAlpha(floatValue2);
                f6gVar.invalidate();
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
