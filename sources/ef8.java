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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ef8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ ef8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        s12 s12Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.o6 = null;
                pb8 pb8Var = photoViewer.D1;
                if (pb8Var != null) {
                    boolean j = pb8Var.b.j();
                    ImageView imageView = photoViewer.b1;
                    if (j) {
                        vsb.s(imageView, xrb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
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
                pf8 pf8Var = photoViewer.M1;
                pf8Var.k1.setTypeface(fa8.e(pf8Var.F1).j);
                pf8Var.P0.setVisibility(0);
                pf8Var.M0.setVisibility(0);
                pf8Var.N0.setVisibility(0);
                u08 u08Var = photoViewer.x4;
                u08Var.f = true;
                int childCount = u08Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    u08Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.o6 = null;
                photoViewer.t4 = (byte) 3;
                photoViewer.d0().M.b(photoViewer.t4 != 0);
                vz5 vz5Var = photoViewer.L1;
                if (vz5Var != null) {
                    vz5Var.b(photoViewer.t4 != 3);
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
                mg8 mg8Var = photoViewer.d;
                if (mg8Var == null || !mg8Var.P()) {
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
                hl.d3(new a68(this, (byte) 18));
                break;
            case 6:
                photoViewer.l6 = 1.0f;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    cv1 cv1Var = photoViewer.k4;
                    if (cv1Var == null && (s12Var = photoViewer.b2) != null) {
                        e eVar = s12Var.Z1;
                        if (eVar instanceof cv1) {
                            cv1Var = (cv1) eVar;
                        }
                    }
                    if (cv1Var != null) {
                        cv1Var.y6(runnable);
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
