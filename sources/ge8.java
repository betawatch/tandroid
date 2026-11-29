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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ge8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ ge8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        o22 o22Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.o6 = null;
                ta8 ta8Var = photoViewer.D1;
                if (ta8Var != null) {
                    boolean j = ta8Var.b.j();
                    ImageView imageView = photoViewer.b1;
                    if (j) {
                        asb.s(imageView, brb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                    photoViewer.f6 = 0.0f;
                    photoViewer.f0.invalidate();
                    break;
                }
                break;
            case 1:
                photoViewer.t3 = null;
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.q2();
                break;
            case 3:
                photoViewer.M1.o0(false);
                re8 re8Var = photoViewer.M1;
                re8Var.k1.setTypeface(j98.e(re8Var.F1).j);
                re8Var.P0.setVisibility(0);
                re8Var.M0.setVisibility(0);
                re8Var.N0.setVisibility(0);
                zz7 zz7Var = photoViewer.x4;
                zz7Var.f = true;
                int childCount = zz7Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    zz7Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.o6 = null;
                photoViewer.t4 = (byte) 3;
                photoViewer.d0().M.b(photoViewer.t4 != 0);
                nz5 nz5Var = photoViewer.L1;
                if (nz5Var != null) {
                    nz5Var.b(photoViewer.t4 != 3);
                }
                photoViewer.n6 = -1;
                float z1 = photoViewer.z1(false);
                photoViewer.Z5 = z1;
                photoViewer.d6 = z1;
                photoViewer.b6 = 0.0f;
                photoViewer.c6 = 0.0f;
                photoViewer.I2(z1);
                photoViewer.u2 = true;
                photoViewer.f0.invalidate();
                of8 of8Var = photoViewer.d;
                if (of8Var == null || !of8Var.P()) {
                    photoViewer.W0();
                    break;
                }
                break;
            case 4:
                AnimatorSet animatorSet = photoViewer.C1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    photoViewer.p1.setVisibility(8);
                    photoViewer.C1 = null;
                    break;
                }
                break;
            case 5:
                hm.c3(new z48(this, (byte) 19));
                break;
            case 6:
                photoViewer.l6 = 1.0f;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    zv1 zv1Var = photoViewer.k4;
                    if (zv1Var == null && (o22Var = photoViewer.b2) != null) {
                        e eVar = o22Var.Z1;
                        if (eVar instanceof zv1) {
                            zv1Var = (zv1) eVar;
                        }
                    }
                    if (zv1Var != null) {
                        zv1Var.z6(runnable);
                        break;
                    } else {
                        runnable.run();
                        photoViewer.o4 = null;
                        break;
                    }
                }
                break;
            case 7:
                photoViewer.o6 = null;
                photoViewer.f0.invalidate();
                break;
            case 8:
                photoViewer.y3[0].setTag(null);
                break;
            default:
                photoViewer.y3[0].setTag(null);
                break;
        }
    }
}
