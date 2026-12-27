// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pr8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ pr8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        s42 s42Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.r6 = null;
                bo8 bo8Var = photoViewer.G1;
                if (bo8Var != null) {
                    boolean j = bo8Var.b.j();
                    ImageView imageView = photoViewer.e1;
                    if (j) {
                        hrd.s(imageView, fqd.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                    photoViewer.i6 = 0.0f;
                    photoViewer.i0.invalidate();
                    break;
                }
                break;
            case 1:
                photoViewer.w3 = null;
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.r2();
                break;
            case 3:
                photoViewer.P1.j0(false);
                bs8 bs8Var = photoViewer.P1;
                bs8Var.Y0.setTypeface(rm8.e(bs8Var.u1).j);
                bs8Var.D0.setVisibility(0);
                bs8Var.A0.setVisibility(0);
                bs8Var.B0.setVisibility(0);
                fd8 fd8Var = photoViewer.A4;
                fd8Var.f = true;
                int childCount = fd8Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    fd8Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.r6 = null;
                photoViewer.w4 = (byte) 3;
                photoViewer.d0().P.b(photoViewer.w4 != 0);
                ia6 ia6Var = photoViewer.O1;
                if (ia6Var != null) {
                    ia6Var.b(photoViewer.w4 != 3);
                }
                photoViewer.q6 = -1;
                float A1 = photoViewer.A1(false);
                photoViewer.c6 = A1;
                photoViewer.g6 = A1;
                photoViewer.e6 = 0.0f;
                photoViewer.f6 = 0.0f;
                photoViewer.J2(A1);
                photoViewer.x2 = true;
                photoViewer.i0.invalidate();
                ys8 ys8Var = photoViewer.d;
                if (ys8Var == null || !ys8Var.P()) {
                    photoViewer.X0();
                    break;
                }
                break;
            case 4:
                AnimatorSet animatorSet = photoViewer.F1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    photoViewer.s1.setVisibility(8);
                    photoViewer.F1 = null;
                    break;
                }
                break;
            case 5:
                an.h3(new vo8(this, (byte) 8));
                break;
            case 6:
                photoViewer.o6 = 1.0f;
                Runnable runnable = photoViewer.r4;
                if (runnable != null) {
                    qx1 qx1Var = photoViewer.n4;
                    if (qx1Var == null && (s42Var = photoViewer.e2) != null) {
                        e eVar = s42Var.n1;
                        if (eVar instanceof qx1) {
                            qx1Var = (qx1) eVar;
                        }
                    }
                    if (qx1Var != null) {
                        qk8 qk8Var = new qk8(this, runnable, (byte) 14);
                        qx1Var.G6(qk8Var);
                        an.i3(qk8Var, 1000L);
                        break;
                    } else {
                        runnable.run();
                        photoViewer.r4 = null;
                        break;
                    }
                }
                break;
            case 7:
                photoViewer.r6 = null;
                photoViewer.i0.invalidate();
                break;
            case 8:
                photoViewer.B3[0].setTag(null);
                break;
            default:
                photoViewer.B3[0].setTag(null);
                break;
        }
    }
}
