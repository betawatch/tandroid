// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.RectF;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nu1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd2 b;
    public final /* synthetic */ pu1 c;

    public /* synthetic */ nu1(pu1 pu1Var, yd2 yd2Var, byte b) {
        this.a = b;
        this.c = pu1Var;
        this.b = yd2Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        yd2 yd2Var = this.b;
        pu1 pu1Var = this.c;
        switch (b) {
            case 0:
                MediaController.y().n0(false);
                yd2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageReceiver photoImage = yd2Var.getPhotoImage();
                float f = photoImage.N0;
                gw1 gw1Var = pu1Var.R;
                RectF cameraRect = gw1Var.q3.getCameraRect();
                float width = f / cameraRect.width();
                yd2Var.getTransitionParams().y0 = true;
                yd2Var.setAlpha(0.0f);
                yd2Var.setTimeAlpha(0.0f);
                int[] iArr = {(int) ((photoImage.L0 - yd2Var.getAnimationOffsetX()) + r11), (int) (((photoImage.M0 + yd2Var.getPaddingTop()) - yd2Var.getTranslationY()) + r11)};
                yd2Var.getLocationOnScreen(iArr);
                float f2 = iArr[0];
                float f3 = iArr[1];
                ix5 cameraContainer = gw1Var.q3.getCameraContainer();
                cameraContainer.getLocationOnScreen(new int[2]);
                cameraContainer.setPivotX(cameraRect.left - r11[0]);
                cameraContainer.setPivotY(cameraRect.top - r11[1]);
                AnimatorSet animatorSet = new AnimatorSet();
                cameraContainer.setImageReceiver(photoImage);
                AnimatorSet animatorSet2 = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, (Property<ix5, Float>) View.SCALE_X, width);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, (Property<ix5, Float>) View.SCALE_Y, width);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cameraContainer, (Property<ix5, Float>) View.TRANSLATION_Y, iArr[1] - cameraRect.top);
                View buttonsLayout = gw1Var.q3.getButtonsLayout();
                Property property = View.ALPHA;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(buttonsLayout, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofInt(gw1Var.q3.getPaint(), to.b, 0), ObjectAnimator.ofFloat(gw1Var.q3.getMuteImageView(), (Property<View, Float>) property, 0.0f));
                animatorSet.setInterpolator(f73.h);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cameraContainer, (Property<ix5, Float>) View.TRANSLATION_X, iArr[0] - cameraRect.left);
                ofFloat4.setInterpolator(f73.f);
                animatorSet2.playTogether(ofFloat4, animatorSet);
                animatorSet2.setDuration(300L);
                r rVar = gw1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(true);
                }
                animatorSet2.addListener(new v5((Object) this, (Object) cameraContainer, (byte) 9));
                animatorSet2.start();
                break;
            default:
                gw1 gw1Var2 = pu1Var.R;
                yd2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                wa7 wa7Var = yd2Var.getMessageObject().N1;
                if (wa7Var != null) {
                    gw1Var2.F6.add(yd2Var);
                    ImageReceiver photoImage2 = yd2Var.getPhotoImage();
                    float f4 = wa7Var.h ? 1.0f : wa7Var.c / photoImage2.N0;
                    int[] iArr2 = new int[2];
                    yd2Var.getTransitionParams().y0 = true;
                    yd2Var.getLocationInWindow(iArr2);
                    iArr2[1] = (int) (iArr2[1] - yd2Var.getTranslationY());
                    if (gw1Var2.a0.Z0()) {
                        iArr2[1] = bm.M(48.0f) + iArr2[1];
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    pn pnVar = new pn("p1", (byte) 8);
                    ou1 ou1Var = new ou1(this, (byte) 0);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(wa7Var, pnVar, f4, 1.0f), ObjectAnimator.ofFloat(wa7Var, new ou1(this, (byte) 1), 0.0f, 1.0f));
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(wa7Var, ou1Var, wa7Var.a, iArr2[0] + (wa7Var.h ? 0.0f : photoImage2.r())), animatorSet4);
                    animatorSet3.setInterpolator(f73.h);
                    animatorSet3.setDuration(460L);
                    animatorSet3.addListener(new o91((Object) this, (byte) 10));
                    animatorSet3.start();
                    ou1 ou1Var2 = new ou1(this, (byte) 2);
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(wa7Var, ou1Var2, 0.0f, 1.0f));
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
