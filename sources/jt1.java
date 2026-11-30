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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jt1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec2 b;
    public final /* synthetic */ lt1 c;

    public /* synthetic */ jt1(lt1 lt1Var, ec2 ec2Var, byte b) {
        this.a = b;
        this.c = lt1Var;
        this.b = ec2Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        ec2 ec2Var = this.b;
        lt1 lt1Var = this.c;
        byte b2 = 8;
        switch (b) {
            case 0:
                MediaController.z().s0(false);
                ec2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageReceiver photoImage = ec2Var.getPhotoImage();
                float f = photoImage.N0;
                cv1 cv1Var = lt1Var.R;
                RectF cameraRect = cv1Var.q3.getCameraRect();
                float width = f / cameraRect.width();
                ec2Var.getTransitionParams().y0 = true;
                ec2Var.setAlpha(0.0f);
                ec2Var.setTimeAlpha(0.0f);
                int[] iArr = {(int) ((photoImage.L0 - ec2Var.getAnimationOffsetX()) + r12), (int) (((photoImage.M0 + ec2Var.getPaddingTop()) - ec2Var.getTranslationY()) + r12)};
                ec2Var.getLocationOnScreen(iArr);
                float f2 = iArr[0];
                float f3 = iArr[1];
                zr5 cameraContainer = cv1Var.q3.getCameraContainer();
                cameraContainer.getLocationOnScreen(new int[2]);
                cameraContainer.setPivotX(cameraRect.left - r12[0]);
                cameraContainer.setPivotY(cameraRect.top - r12[1]);
                AnimatorSet animatorSet = new AnimatorSet();
                cameraContainer.setImageReceiver(photoImage);
                AnimatorSet animatorSet2 = new AnimatorSet();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cameraContainer, (Property<zr5, Float>) View.SCALE_X, width);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(cameraContainer, (Property<zr5, Float>) View.SCALE_Y, width);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(cameraContainer, (Property<zr5, Float>) View.TRANSLATION_Y, iArr[1] - cameraRect.top);
                View buttonsLayout = cv1Var.q3.getButtonsLayout();
                Property property = View.ALPHA;
                animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(buttonsLayout, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofInt(cv1Var.q3.getPaint(), rn.b, 0), ObjectAnimator.ofFloat(cv1Var.q3.getMuteImageView(), (Property<View, Float>) property, 0.0f));
                animatorSet.setInterpolator(t43.h);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(cameraContainer, (Property<zr5, Float>) View.TRANSLATION_X, iArr[0] - cameraRect.left);
                ofFloat4.setInterpolator(t43.f);
                animatorSet2.playTogether(ofFloat4, animatorSet);
                animatorSet2.setDuration(300L);
                r rVar = cv1Var.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(true);
                }
                animatorSet2.addListener(new v5(this, cameraContainer, (byte) 8));
                animatorSet2.start();
                break;
            default:
                cv1 cv1Var2 = lt1Var.R;
                ec2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                u57 u57Var = ec2Var.getMessageObject().N1;
                if (u57Var != null) {
                    cv1Var2.F6.add(ec2Var);
                    ImageReceiver photoImage2 = ec2Var.getPhotoImage();
                    float f4 = u57Var.h ? 1.0f : u57Var.c / photoImage2.N0;
                    int[] iArr2 = new int[2];
                    ec2Var.getTransitionParams().y0 = true;
                    ec2Var.getLocationInWindow(iArr2);
                    iArr2[1] = (int) (iArr2[1] - ec2Var.getTranslationY());
                    if (cv1Var2.a0.a1()) {
                        iArr2[1] = gl.M(48.0f) + iArr2[1];
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    pm pmVar = new pm("p1", (byte) 8);
                    kt1 kt1Var = new kt1(this, (byte) 0);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(u57Var, pmVar, f4, 1.0f), ObjectAnimator.ofFloat(u57Var, new kt1(this, (byte) 1), 0.0f, 1.0f));
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(u57Var, kt1Var, u57Var.a, iArr2[0] + (u57Var.h ? 0.0f : photoImage2.r())), animatorSet4);
                    animatorSet3.setInterpolator(t43.h);
                    animatorSet3.setDuration(460L);
                    animatorSet3.addListener(new lb1(this, b2));
                    animatorSet3.start();
                    kt1 kt1Var2 = new kt1(this, (byte) 2);
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(u57Var, kt1Var2, 0.0f, 1.0f));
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
