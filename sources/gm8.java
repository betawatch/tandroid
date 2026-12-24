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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gm8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ gm8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        u22 u22Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.o6 = null;
                si8 si8Var = photoViewer.D1;
                if (si8Var != null) {
                    boolean j = si8Var.b.j();
                    ImageView imageView = photoViewer.b1;
                    if (j) {
                        r1c.s(imageView, p0c.ig, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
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
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.r2();
                break;
            case 3:
                photoViewer.M1.j0(false);
                sm8 sm8Var = photoViewer.M1;
                sm8Var.V0.setTypeface(hh8.e(sm8Var.r1).j);
                sm8Var.A0.setVisibility(0);
                sm8Var.x0.setVisibility(0);
                sm8Var.y0.setVisibility(0);
                y78 y78Var = photoViewer.x4;
                y78Var.f = true;
                int childCount = y78Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    y78Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.o6 = null;
                photoViewer.t4 = (byte) 3;
                photoViewer.d0().M.b(photoViewer.t4 != 0);
                r46 r46Var = photoViewer.L1;
                if (r46Var != null) {
                    r46Var.b(photoViewer.t4 != 3);
                }
                photoViewer.n6 = -1;
                float A1 = photoViewer.A1(false);
                photoViewer.Z5 = A1;
                photoViewer.d6 = A1;
                photoViewer.b6 = 0.0f;
                photoViewer.c6 = 0.0f;
                photoViewer.J2(A1);
                photoViewer.u2 = true;
                photoViewer.f0.invalidate();
                qn8 qn8Var = photoViewer.d;
                if (qn8Var == null || !qn8Var.P()) {
                    photoViewer.X0();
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
                bm.g3(new zm8(this, (byte) 0));
                break;
            case 6:
                photoViewer.l6 = 1.0f;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    zv1 zv1Var = photoViewer.k4;
                    if (zv1Var == null && (u22Var = photoViewer.b2) != null) {
                        e eVar = u22Var.k1;
                        if (eVar instanceof zv1) {
                            zv1Var = (zv1) eVar;
                        }
                    }
                    if (zv1Var != null) {
                        vk8 vk8Var = new vk8(this, runnable, (byte) 7);
                        zv1Var.y6(vk8Var);
                        bm.h3(vk8Var, 1000L);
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
