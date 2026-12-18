// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gv1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf2 b;
    public final /* synthetic */ iv1 c;

    public /* synthetic */ gv1(iv1 iv1Var, bf2 bf2Var, byte b) {
        this.a = b;
        this.c = iv1Var;
        this.b = bf2Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        bf2 bf2Var = this.b;
        iv1 iv1Var = this.c;
        switch (b) {
            case 0:
                MediaController.x().n0(false);
                bf2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageReceiver photoImage = bf2Var.getPhotoImage();
                float f = photoImage.Q0;
                zw1 zw1Var = iv1Var.U;
                RectF cameraRect = zw1Var.t3.getCameraRect();
                final float width = f / cameraRect.width();
                bf2Var.getTransitionParams().y0 = true;
                bf2Var.setAlpha(0.0f);
                bf2Var.setTimeAlpha(0.0f);
                int[] iArr = {(int) ((photoImage.O0 - bf2Var.getAnimationOffsetX()) + r12), (int) (((photoImage.P0 + bf2Var.getPaddingTop()) - bf2Var.getTranslationY()) + r12)};
                bf2Var.getLocationOnScreen(iArr);
                float f2 = iArr[0];
                float f3 = iArr[1];
                final o26 cameraContainer = zw1Var.t3.getCameraContainer();
                cameraContainer.getLocationOnScreen(new int[2]);
                cameraContainer.setPivotX(cameraRect.left - r12[0]);
                cameraContainer.setPivotY(cameraRect.top - r12[1]);
                cameraContainer.setImageReceiver(photoImage);
                AnimatorSet animatorSet = new AnimatorSet();
                float centerX = cameraRect.centerX();
                float centerY = cameraRect.centerY();
                float f4 = (f / 2.0f) + iArr[0];
                float f5 = (photoImage.R0 / 2.0f) + iArr[1];
                float translationX = cameraContainer.getTranslationX() + (centerX - r12[0]);
                float translationY = cameraContainer.getTranslationY() + (centerY - r12[1]);
                cameraContainer.setOutlineProvider(new fv1(translationX, cameraRect.width() / 2.0f, translationY));
                AnimatorSet animatorSet2 = new AnimatorSet();
                View buttonsLayout = zw1Var.t3.getButtonsLayout();
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(buttonsLayout, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofInt(zw1Var.t3.getPaint(), uo.b, 0), ObjectAnimator.ofFloat(zw1Var.t3.getMuteImageView(), (Property<View, Float>) property, 0.0f));
                animatorSet2.setDuration(200L);
                animatorSet2.setInterpolator(i83.h);
                final float f6 = f4 - centerX;
                final float f7 = f5 - centerY;
                cameraContainer.setPivotX(translationX);
                cameraContainer.setPivotY(translationY);
                final float translationX2 = cameraContainer.getTranslationX();
                final float translationY2 = cameraContainer.getTranslationY();
                float max = Math.max(1.0f, (float) Math.hypot(f6, f7));
                final float f8 = 0.35f * f6;
                final float min = Math.min(0.0f, f7) - (0.14f * max);
                final float f9 = max / 0.3f;
                final float translationZ = cameraContainer.getTranslationZ();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setDuration(640L);
                ofFloat.setInterpolator(new LinearInterpolator());
                final float[] fArr = {-1.0f, 0.0f, 0.0f};
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jzc
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float f10;
                        float f11;
                        float animatedFraction = (valueAnimator.getAnimatedFraction() * 640.0f) / 1000.0f;
                        float d = valueAnimator.getAnimatedFraction() >= 1.0f ? 1.0f : kzc.d(animatedFraction, 0.5f, 0.74f);
                        float f12 = 2.0f * d * (1.0f - d);
                        float f13 = d * d;
                        float f14 = (f6 * f13) + (f8 * f12);
                        float f15 = (f13 * f7) + (f12 * min);
                        float[] fArr2 = fArr;
                        float f16 = fArr2[0];
                        if (f16 < 0.0f || animatedFraction <= f16) {
                            f10 = 0.0f;
                            f11 = 0.0f;
                        } else {
                            float f17 = animatedFraction - f16;
                            f10 = (f14 - fArr2[1]) / f17;
                            f11 = (f15 - fArr2[2]) / f17;
                        }
                        fArr2[0] = animatedFraction;
                        fArr2[1] = f14;
                        fArr2[2] = f15;
                        double d2 = f10;
                        double d3 = f11;
                        float hypot = (float) Math.hypot(d2, d3);
                        float f18 = f9;
                        float min2 = Math.min(hypot / f18, 1.0f);
                        float z = nk4.z(width, 1.0f, d, 1.0f);
                        float f19 = (min2 * 0.1f) + 1.0f;
                        double atan2 = (float) Math.atan2(d3, d2);
                        float cos = (float) (Math.cos(atan2) * Math.cos(atan2));
                        float f20 = 1.0f - cos;
                        float f21 = (f20 / f19) + (f19 * cos);
                        float f22 = (cos / f19) + (f20 * f19);
                        float max2 = Math.max(-1.0f, Math.min(1.0f, f10 / f18)) * 0.12f;
                        float f23 = translationX2 + f14;
                        o26 o26Var = cameraContainer;
                        o26Var.setTranslationX(f23);
                        o26Var.setTranslationY(translationY2 + f15);
                        if (hypot <= 0.0f) {
                            f21 = 1.0f;
                        }
                        o26Var.setScaleX(f21 * z);
                        if (hypot <= 0.0f) {
                            f22 = 1.0f;
                        }
                        o26Var.setScaleY(z * f22);
                        o26Var.setRotation((float) Math.toDegrees(max2));
                        o26Var.setTranslationZ((cm.M(14.0f) * ((float) Math.sin(Math.max(0.0f, Math.min(1.0f, d)) * 3.141592653589793d))) + translationZ);
                    }
                });
                animatorSet.playTogether(ofFloat, animatorSet2);
                s sVar = zw1Var.t3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(true);
                }
                animatorSet.addListener(new v5((Object) this, (Object) cameraContainer, (byte) 9));
                animatorSet.start();
                break;
            default:
                zw1 zw1Var2 = iv1Var.U;
                bf2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                qg7 qg7Var = bf2Var.getMessageObject().N1;
                if (qg7Var != null) {
                    zw1Var2.I6.add(bf2Var);
                    ImageReceiver photoImage2 = bf2Var.getPhotoImage();
                    float f10 = qg7Var.h ? 1.0f : qg7Var.c / photoImage2.Q0;
                    int[] iArr2 = new int[2];
                    bf2Var.getTransitionParams().y0 = true;
                    bf2Var.getLocationInWindow(iArr2);
                    iArr2[1] = (int) (iArr2[1] - bf2Var.getTranslationY());
                    if (zw1Var2.d0.c1()) {
                        iArr2[1] = cm.M(48.0f) + iArr2[1];
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    qn qnVar = new qn("p1", (byte) 8);
                    hv1 hv1Var = new hv1(this, (byte) 0);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(qg7Var, qnVar, f10, 1.0f), ObjectAnimator.ofFloat(qg7Var, new hv1(this, (byte) 1), 0.0f, 1.0f));
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(qg7Var, hv1Var, qg7Var.a, iArr2[0] + (qg7Var.h ? 0.0f : photoImage2.q())), animatorSet4);
                    animatorSet3.setInterpolator(i83.h);
                    animatorSet3.setDuration(460L);
                    animatorSet3.addListener(new fa1((Object) this, (byte) 10));
                    animatorSet3.start();
                    hv1 hv1Var2 = new hv1(this, (byte) 2);
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(qg7Var, hv1Var2, 0.0f, 1.0f));
                    animatorSet5.setDuration(100L);
                    animatorSet5.setStartDelay(150L);
                    animatorSet5.setInterpolator(new DecelerateInterpolator());
                    animatorSet5.start();
                    break;
                }
                break;
        }
        return true;
    }
}
