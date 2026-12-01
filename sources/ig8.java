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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ig8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ ig8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        j22 j22Var;
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.o6 = null;
                tc8 tc8Var = photoViewer.D1;
                if (tc8Var != null) {
                    boolean j = tc8Var.b.j();
                    ImageView imageView = photoViewer.b1;
                    if (j) {
                        aub.s(imageView, ctb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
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
                photoViewer.M1.p0(false);
                tg8 tg8Var = photoViewer.M1;
                tg8Var.k1.setTypeface(jb8.e(tg8Var.F1).j);
                tg8Var.P0.setVisibility(0);
                tg8Var.M0.setVisibility(0);
                tg8Var.N0.setVisibility(0);
                y18 y18Var = photoViewer.x4;
                y18Var.f = true;
                int childCount = y18Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    y18Var.getChildAt(i).setVisibility(4);
                }
                photoViewer.o6 = null;
                photoViewer.t4 = (byte) 3;
                photoViewer.d0().M.b(photoViewer.t4 != 0);
                t06 t06Var = photoViewer.L1;
                if (t06Var != null) {
                    t06Var.b(photoViewer.t4 != 3);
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
                qh8 qh8Var = photoViewer.d;
                if (qh8Var == null || !qh8Var.P()) {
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
                gl.d3(new a78(this, (byte) 19));
                break;
            case 6:
                photoViewer.l6 = 1.0f;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    ov1 ov1Var = photoViewer.k4;
                    if (ov1Var == null && (j22Var = photoViewer.b2) != null) {
                        e eVar = j22Var.k1;
                        if (eVar instanceof ov1) {
                            ov1Var = (ov1) eVar;
                        }
                    }
                    if (ov1Var != null) {
                        l68 l68Var = new l68(this, runnable, (byte) 17);
                        ov1Var.y6(l68Var);
                        gl.e3(l68Var, 1000L);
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
