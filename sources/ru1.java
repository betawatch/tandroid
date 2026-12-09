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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ru1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vd2 b;
    public final /* synthetic */ tu1 c;

    public /* synthetic */ ru1(tu1 tu1Var, vd2 vd2Var, byte b) {
        this.a = b;
        this.c = tu1Var;
        this.b = vd2Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        vd2 vd2Var = this.b;
        tu1 tu1Var = this.c;
        switch (b) {
            case 0:
                MediaController.z().r0(false);
                vd2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageReceiver photoImage = vd2Var.getPhotoImage();
                float f = photoImage.N0;
                kw1 kw1Var = tu1Var.R;
                RectF cameraRect = kw1Var.q3.getCameraRect();
                float width = f / cameraRect.width();
                vd2Var.getTransitionParams().y0 = true;
                vd2Var.setAlpha(0.0f);
                vd2Var.setTimeAlpha(0.0f);
                int[] iArr = {(int) ((photoImage.L0 - vd2Var.getAnimationOffsetX()) + r11), (int) (((photoImage.M0 + vd2Var.getPaddingTop()) - vd2Var.getTranslationY()) + r11)};
                vd2Var.getLocationOnScreen(iArr);
                float f2 = iArr[0];
                float f3 = iArr[1];
                mw5 cameraContainer = kw1Var.q3.getCameraContainer();
                cameraContainer.getLocationOnScreen(new int[2]);
                cameraContainer.setPivotX(cameraRect.left - r11[0]);
                cameraContainer.setPivotY(cameraRect.top - r11[1]);
                AnimatorSet animatorSet = new AnimatorSet();
                cameraContainer.setImageReceiver(photoImage);
                AnimatorSet animatorSet2 = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, (Property<mw5, Float>) View.SCALE_X, width);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, (Property<mw5, Float>) View.SCALE_Y, width);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cameraContainer, (Property<mw5, Float>) View.TRANSLATION_Y, iArr[1] - cameraRect.top);
                View buttonsLayout = kw1Var.q3.getButtonsLayout();
                Property property = View.ALPHA;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(buttonsLayout, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofInt(kw1Var.q3.getPaint(), so.b, 0), ObjectAnimator.ofFloat(kw1Var.q3.getMuteImageView(), (Property<View, Float>) property, 0.0f));
                animatorSet.setInterpolator(t63.h);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cameraContainer, (Property<mw5, Float>) View.TRANSLATION_X, iArr[0] - cameraRect.left);
                ofFloat4.setInterpolator(t63.f);
                animatorSet2.playTogether(ofFloat4, animatorSet);
                animatorSet2.setDuration(300L);
                r rVar = kw1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(true);
                }
                animatorSet2.addListener(new v5(this, cameraContainer, (byte) 9));
                animatorSet2.start();
                break;
            default:
                kw1 kw1Var2 = tu1Var.R;
                vd2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                la7 la7Var = vd2Var.getMessageObject().N1;
                if (la7Var != null) {
                    kw1Var2.F6.add(vd2Var);
                    ImageReceiver photoImage2 = vd2Var.getPhotoImage();
                    float f4 = la7Var.h ? 1.0f : la7Var.c / photoImage2.N0;
                    int[] iArr2 = new int[2];
                    vd2Var.getTransitionParams().y0 = true;
                    vd2Var.getLocationInWindow(iArr2);
                    iArr2[1] = (int) (iArr2[1] - vd2Var.getTranslationY());
                    if (kw1Var2.a0.Z0()) {
                        iArr2[1] = bm.M(48.0f) + iArr2[1];
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    pn pnVar = new pn("p1", (byte) 8);
                    su1 su1Var = new su1(this, (byte) 0);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(la7Var, pnVar, f4, 1.0f), ObjectAnimator.ofFloat(la7Var, new su1(this, (byte) 1), 0.0f, 1.0f));
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(la7Var, su1Var, la7Var.a, iArr2[0] + (la7Var.h ? 0.0f : photoImage2.r())), animatorSet4);
                    animatorSet3.setInterpolator(t63.h);
                    animatorSet3.setDuration(460L);
                    animatorSet3.addListener(new l91((Object) this, (byte) 10));
                    animatorSet3.start();
                    su1 su1Var2 = new su1(this, (byte) 2);
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(la7Var, su1Var2, 0.0f, 1.0f));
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
