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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class iu1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ld2 b;
    public final /* synthetic */ ku1 c;

    public /* synthetic */ iu1(ku1 ku1Var, ld2 ld2Var, byte b) {
        this.a = b;
        this.c = ku1Var;
        this.b = ld2Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        ld2 ld2Var = this.b;
        ku1 ku1Var = this.c;
        switch (b) {
            case 0:
                MediaController.y().q0(false);
                ld2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageReceiver photoImage = ld2Var.getPhotoImage();
                float f = photoImage.N0;
                bw1 bw1Var = ku1Var.R;
                RectF cameraRect = bw1Var.q3.getCameraRect();
                float width = f / cameraRect.width();
                ld2Var.getTransitionParams().y0 = true;
                ld2Var.setAlpha(0.0f);
                ld2Var.setTimeAlpha(0.0f);
                int[] iArr = {(int) ((photoImage.L0 - ld2Var.getAnimationOffsetX()) + r12), (int) (((photoImage.M0 + ld2Var.getPaddingTop()) - ld2Var.getTranslationY()) + r12)};
                ld2Var.getLocationOnScreen(iArr);
                float f2 = iArr[0];
                float f3 = iArr[1];
                tu5 cameraContainer = bw1Var.q3.getCameraContainer();
                cameraContainer.getLocationOnScreen(new int[2]);
                cameraContainer.setPivotX(cameraRect.left - r12[0]);
                cameraContainer.setPivotY(cameraRect.top - r12[1]);
                AnimatorSet animatorSet = new AnimatorSet();
                cameraContainer.setImageReceiver(photoImage);
                AnimatorSet animatorSet2 = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, (Property<tu5, Float>) View.SCALE_X, width);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, (Property<tu5, Float>) View.SCALE_Y, width);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cameraContainer, (Property<tu5, Float>) View.TRANSLATION_Y, iArr[1] - cameraRect.top);
                View buttonsLayout = bw1Var.q3.getButtonsLayout();
                Property property = View.ALPHA;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(buttonsLayout, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofInt(bw1Var.q3.getPaint(), fo.b, 0), ObjectAnimator.ofFloat(bw1Var.q3.getMuteImageView(), (Property<View, Float>) property, 0.0f));
                animatorSet.setInterpolator(j63.h);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cameraContainer, (Property<tu5, Float>) View.TRANSLATION_X, iArr[0] - cameraRect.left);
                ofFloat4.setInterpolator(j63.f);
                animatorSet2.playTogether(ofFloat4, animatorSet);
                animatorSet2.setDuration(300L);
                r rVar = bw1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(true);
                }
                animatorSet2.addListener(new v5(this, cameraContainer, (byte) 8));
                animatorSet2.start();
                break;
            default:
                bw1 bw1Var2 = ku1Var.R;
                ld2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                o87 o87Var = ld2Var.getMessageObject().N1;
                if (o87Var != null) {
                    bw1Var2.F6.add(ld2Var);
                    ImageReceiver photoImage2 = ld2Var.getPhotoImage();
                    float f4 = o87Var.h ? 1.0f : o87Var.c / photoImage2.N0;
                    int[] iArr2 = new int[2];
                    ld2Var.getTransitionParams().y0 = true;
                    ld2Var.getLocationInWindow(iArr2);
                    iArr2[1] = (int) (iArr2[1] - ld2Var.getTranslationY());
                    if (bw1Var2.a0.a1()) {
                        iArr2[1] = ol.M(48.0f) + iArr2[1];
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    cn cnVar = new cn("p1", (byte) 8);
                    ju1 ju1Var = new ju1(this, (byte) 0);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(o87Var, cnVar, f4, 1.0f), ObjectAnimator.ofFloat(o87Var, new ju1(this, (byte) 1), 0.0f, 1.0f));
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(o87Var, ju1Var, o87Var.a, iArr2[0] + (o87Var.h ? 0.0f : photoImage2.r())), animatorSet4);
                    animatorSet3.setInterpolator(j63.h);
                    animatorSet3.setDuration(460L);
                    animatorSet3.addListener(new z81((Object) this, (byte) 10));
                    animatorSet3.start();
                    ju1 ju1Var2 = new ju1(this, (byte) 2);
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(o87Var, ju1Var2, 0.0f, 1.0f));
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
