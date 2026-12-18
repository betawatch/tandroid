// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class or8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ PhotoViewer c;

    public /* synthetic */ or8(PhotoViewer photoViewer, boolean z, byte b) {
        this.a = b;
        this.c = photoViewer;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        PhotoViewer photoViewer = this.c;
        switch (b) {
            case 1:
                if (animator.equals(photoViewer.x)) {
                    photoViewer.x = null;
                    break;
                }
                break;
            case 2:
                if (animator.equals(photoViewer.P)) {
                    photoViewer.P = null;
                    break;
                }
                break;
            case 3:
                photoViewer.e8 = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        PhotoViewer photoViewer = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    photoViewer.l3.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (animator.equals(photoViewer.x)) {
                    if (!z) {
                        photoViewer.b1.setVisibility(4);
                    }
                    photoViewer.x = null;
                    break;
                }
                break;
            case 2:
                if (animator.equals(photoViewer.P)) {
                    if (!z) {
                        photoViewer.J.setVisibility(4);
                        if (photoViewer.m0.getTag() != null) {
                            photoViewer.m0.setVisibility(4);
                        }
                        if (photoViewer.U1.getTag() != null) {
                            photoViewer.U1.setVisibility(4);
                        }
                    }
                    photoViewer.P = null;
                    break;
                }
                break;
            default:
                if (animator.equals(photoViewer.e8)) {
                    photoViewer.e8 = new AnimatorSet();
                    if (z) {
                        photoViewer.Y7.setVisibility(0);
                        photoViewer.Z7.setVisibility(0);
                        AnimatorSet animatorSet = photoViewer.e8;
                        rs8 rs8Var = photoViewer.Y7;
                        Property property = View.TRANSLATION_Y;
                        animatorSet.playTogether(ObjectAnimator.ofFloat(rs8Var, (Property<rs8, Float>) property, 0.0f), ObjectAnimator.ofFloat(photoViewer.Z7, (Property<ud2, Float>) property, 0.0f));
                    } else {
                        if (photoViewer.U4) {
                            photoViewer.n0.setVisibility(8);
                            photoViewer.n0.setAlpha(0.0f);
                            photoViewer.n0.setBackgroundColor(photoViewer.g2 == 11 ? -16777216 : 2130706432);
                        }
                        photoViewer.Y7.setVisibility(4);
                        photoViewer.Z7.setVisibility(4);
                        AnimatorSet animatorSet2 = photoViewer.e8;
                        iq0 iq0Var = photoViewer.T0;
                        Property property2 = View.TRANSLATION_Y;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(iq0Var, (Property<iq0, Float>) property2, 0.0f), ObjectAnimator.ofFloat(photoViewer.T0, (Property<iq0, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(photoViewer.W0, (Property<ln3, Float>) property2, 0.0f));
                    }
                    photoViewer.e8.addListener(new ra8(this, (byte) 19));
                    photoViewer.e8.setDuration(200L);
                    photoViewer.e8.setInterpolator(cm.F);
                    photoViewer.e8.start();
                    break;
                }
                break;
        }
    }
}
