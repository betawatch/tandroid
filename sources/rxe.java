// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rxe implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rxe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((txe) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                uye uyeVar = (uye) obj;
                uyeVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uyeVar.invalidate();
                break;
            case 2:
                wye wyeVar = (wye) obj;
                Float f = (Float) valueAnimator.getAnimatedValue();
                wyeVar.w = f.floatValue();
                wyeVar.f.a(f);
                View view = wyeVar.a;
                view.setAlpha(1.0f - wye.c(0.05f, 0.45f, wyeVar.w));
                view.setScaleX(1.0f - (wyeVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = wyeVar.b;
                editTextBoldCursor.setAlpha(wye.c(0.3f, 0.9f, wyeVar.w));
                editTextBoldCursor.setTranslationX((1.0f - wyeVar.w) * w50.d(80.0f, wyeVar.getWidth(), 0));
                wyeVar.invalidate();
                break;
            case 3:
                ((nze) obj).G0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                mze mzeVar = (mze) obj;
                mzeVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mzeVar.c();
                break;
            case 5:
                zze zzeVar = (zze) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF = zzeVar.n;
                RectF rectF2 = zzeVar.o;
                if (!zzeVar.s) {
                    zzeVar.e();
                    float interpolation = zzeVar.k.getInterpolation(Math.min(1.0f, floatValue * 2.0f));
                    s42 s42Var = zzeVar.a;
                    if (s42Var != null) {
                        s42Var.V0(interpolation);
                    } else {
                        zzeVar.c.setTranslationY(r5.getHeight() * interpolation);
                    }
                    if (zzeVar.p != null && !rectF2.isEmpty()) {
                        gxe pendingDiamond = zzeVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            a5e a5eVar = zzeVar.p;
                            TL_wallet.walletTransaction wallettransaction = zzeVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = a5eVar.c0;
                            if (wallettransaction2 != null && y4e.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF2.set(zzeVar.d(pendingDiamond));
                            }
                        }
                        float f2 = 1.0f - floatValue;
                        float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                        float min = Math.min(rectF.centerY(), rectF2.centerY()) - an.M(150.0f);
                        float f3 = f2 * f2;
                        float f4 = f2 * 2.0f * floatValue;
                        float f5 = floatValue * floatValue;
                        float centerX2 = (rectF2.centerX() * f5) + (centerX * f4) + (rectF.centerX() * f3);
                        float centerY = (rectF2.centerY() * f5) + (f4 * min) + (rectF.centerY() * f3);
                        zzeVar.c(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue) + rectF.width());
                        if (floatValue < 0.92f) {
                            zzeVar.j.g(centerX2, centerY);
                        }
                        zzeVar.h.invalidate();
                        break;
                    }
                }
                break;
            case 6:
                v2f v2fVar = (v2f) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v2fVar.b0 = floatValue2;
                v2fVar.c0.setAlpha(floatValue2);
                v2fVar.invalidate();
                break;
            default:
                tv tvVar = (tv) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tvVar.e0 = floatValue3;
                tvVar.j(floatValue3);
                tvVar.f0.setAlpha(tvVar.e0);
                tvVar.V.setTranslationX(an.M(56.0f) * tvVar.e0);
                tvVar.S.setTranslationX(an.M(112.0f) * tvVar.e0);
                tvVar.invalidate();
                break;
        }
    }
}
