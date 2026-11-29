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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gu1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd2 b;
    public final /* synthetic */ iu1 c;

    public /* synthetic */ gu1(iu1 iu1Var, bd2 bd2Var, byte b) {
        this.a = b;
        this.c = iu1Var;
        this.b = bd2Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        bd2 bd2Var = this.b;
        iu1 iu1Var = this.c;
        switch (b) {
            case 0:
                MediaController.z().r0(false);
                bd2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageReceiver photoImage = bd2Var.getPhotoImage();
                float f = photoImage.N0;
                zv1 zv1Var = iu1Var.R;
                RectF cameraRect = zv1Var.q3.getCameraRect();
                float width = f / cameraRect.width();
                bd2Var.getTransitionParams().y0 = true;
                bd2Var.setAlpha(0.0f);
                bd2Var.setTimeAlpha(0.0f);
                int[] iArr = {(int) ((photoImage.L0 - bd2Var.getAnimationOffsetX()) + r12), (int) (((photoImage.M0 + bd2Var.getPaddingTop()) - bd2Var.getTranslationY()) + r12)};
                bd2Var.getLocationOnScreen(iArr);
                float f2 = iArr[0];
                float f3 = iArr[1];
                us5 cameraContainer = zv1Var.q3.getCameraContainer();
                cameraContainer.getLocationOnScreen(new int[2]);
                cameraContainer.setPivotX(cameraRect.left - r12[0]);
                cameraContainer.setPivotY(cameraRect.top - r12[1]);
                AnimatorSet animatorSet = new AnimatorSet();
                cameraContainer.setImageReceiver(photoImage);
                AnimatorSet animatorSet2 = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, (Property<us5, Float>) View.SCALE_X, width);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, (Property<us5, Float>) View.SCALE_Y, width);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cameraContainer, (Property<us5, Float>) View.TRANSLATION_Y, iArr[1] - cameraRect.top);
                View buttonsLayout = zv1Var.q3.getButtonsLayout();
                Property property = View.ALPHA;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(buttonsLayout, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofInt(zv1Var.q3.getPaint(), to.b, 0), ObjectAnimator.ofFloat(zv1Var.q3.getMuteImageView(), (Property<View, Float>) property, 0.0f));
                animatorSet.setInterpolator(r53.h);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cameraContainer, (Property<us5, Float>) View.TRANSLATION_X, iArr[0] - cameraRect.left);
                ofFloat4.setInterpolator(r53.f);
                animatorSet2.playTogether(ofFloat4, animatorSet);
                animatorSet2.setDuration(300L);
                r rVar = zv1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(true);
                }
                animatorSet2.addListener(new v5(this, cameraContainer, (byte) 8));
                animatorSet2.start();
                break;
            default:
                zv1 zv1Var2 = iu1Var.R;
                bd2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                o67 o67Var = bd2Var.getMessageObject().N1;
                if (o67Var != null) {
                    zv1Var2.F6.add(bd2Var);
                    ImageReceiver photoImage2 = bd2Var.getPhotoImage();
                    float f4 = o67Var.h ? 1.0f : o67Var.c / photoImage2.N0;
                    int[] iArr2 = new int[2];
                    bd2Var.getTransitionParams().y0 = true;
                    bd2Var.getLocationInWindow(iArr2);
                    iArr2[1] = (int) (iArr2[1] - bd2Var.getTranslationY());
                    if (zv1Var2.a0.c1()) {
                        iArr2[1] = hm.L(48.0f) + iArr2[1];
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    qn qnVar = new qn("p1", (byte) 8);
                    hu1 hu1Var = new hu1(this, (byte) 0);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(o67Var, qnVar, f4, 1.0f), ObjectAnimator.ofFloat(o67Var, new hu1(this, (byte) 1), 0.0f, 1.0f));
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(o67Var, hu1Var, o67Var.a, iArr2[0] + (o67Var.h ? 0.0f : photoImage2.r())), animatorSet4);
                    animatorSet3.setInterpolator(r53.h);
                    animatorSet3.setDuration(460L);
                    animatorSet3.addListener(new c91((Object) this, (byte) 10));
                    animatorSet3.start();
                    hu1 hu1Var2 = new hu1(this, (byte) 2);
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(o67Var, hu1Var2, 0.0f, 1.0f));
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
