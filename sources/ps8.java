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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ps8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ ps8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        t42 t42Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.r6 = null;
                bp8 bp8Var = photoViewer.G1;
                if (bp8Var != null) {
                    boolean j = bp8Var.b.j();
                    ImageView imageView = photoViewer.e1;
                    if (j) {
                        qsd.s(imageView, ord.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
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
                bt8 bt8Var = photoViewer.P1;
                bt8Var.Y0.setTypeface(rn8.e(bt8Var.u1).j);
                bt8Var.D0.setVisibility(0);
                bt8Var.A0.setVisibility(0);
                bt8Var.B0.setVisibility(0);
                fe8 fe8Var = photoViewer.A4;
                fe8Var.f = true;
                int childCount = fe8Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    fe8Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.r6 = null;
                photoViewer.w4 = (byte) 3;
                photoViewer.d0().P.b(photoViewer.w4 != 0);
                ka6 ka6Var = photoViewer.O1;
                if (ka6Var != null) {
                    ka6Var.b(photoViewer.w4 != 3);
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
                yt8 yt8Var = photoViewer.d;
                if (yt8Var == null || !yt8Var.P()) {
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
                an.h3(new vp8(this, (byte) 8));
                break;
            case 6:
                photoViewer.o6 = 1.0f;
                Runnable runnable = photoViewer.r4;
                if (runnable != null) {
                    rx1 rx1Var = photoViewer.n4;
                    if (rx1Var == null && (t42Var = photoViewer.e2) != null) {
                        e eVar = t42Var.n1;
                        if (eVar instanceof rx1) {
                            rx1Var = (rx1) eVar;
                        }
                    }
                    if (rx1Var != null) {
                        wi8 wi8Var = new wi8(this, runnable, (byte) 17);
                        rx1Var.G6(wi8Var);
                        an.i3(wi8Var, 1000L);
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
