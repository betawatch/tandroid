// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pl4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pl4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        cy7 cy7Var;
        fza fzaVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                sl4 sl4Var = (sl4) obj;
                sl4Var.h = f;
                sl4Var.i();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                ya5 ya5Var = (ya5) obj;
                ya5Var.h = f;
                ya5Var.a.invalidate();
                xa5 xa5Var = (xa5) runnable;
                if (xa5Var != null) {
                    xa5Var.run();
                    break;
                }
                break;
            case 2:
                ey7 ey7Var = (ey7) obj;
                ey7Var.n = f;
                ey7Var.invalidate();
                if (animator == ey7Var.r && (cy7Var = (cy7) runnable) != null) {
                    cy7Var.run();
                    break;
                }
                break;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.o6 = null;
                photoViewer.e6 = 0.0f;
                photoViewer.a6 = 0.0f;
                photoViewer.f6 = 0.0f;
                float z1 = photoViewer.z1(false);
                photoViewer.d6 = z1;
                photoViewer.Z5 = z1;
                photoViewer.f0.invalidate();
                CropAreaView cropAreaView = photoViewer.D1.b.a;
                float z12 = photoViewer.z1(false);
                cropAreaView.o0 = 0.0f;
                cropAreaView.p0 = z12;
                cropAreaView.q0 = 0.0f;
                cropAreaView.r0 = 0.0f;
                cropAreaView.invalidate();
                photoViewer.D1.c.setRotated(false);
                if (Math.abs(f) > 0.0f) {
                    pb8 pb8Var = photoViewer.D1;
                    e43 e43Var = pb8Var.c;
                    if (e43Var != null) {
                        e43Var.b(0.0f);
                        e43Var.setRotated(false);
                    }
                    boolean m = pb8Var.b.m(f);
                    ImageView imageView = photoViewer.c1;
                    if (m) {
                        vsb.s(imageView, xrb.qg, photoViewer.w2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                mq6 mq6Var = photoViewer.W4.c;
                if (mq6Var != null) {
                    mq6Var.b = 0.0f;
                    mq6Var.a = 0.0f;
                    mq6Var.f = 1.0f;
                    mq6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 4:
                gza gzaVar = (gza) obj;
                gzaVar.E = f;
                gzaVar.invalidate();
                if (animator == gzaVar.F && (fzaVar = (fza) runnable) != null) {
                    fzaVar.run();
                    break;
                }
                break;
            default:
                qfb qfbVar = (qfb) obj;
                qfbVar.M = null;
                qfbVar.J = f;
                qfbVar.i();
                qfbVar.r.invalidate();
                qfbVar.n.invalidate();
                runnable.run();
                qfbVar.Q.e();
                lq7.e().k(100, 512);
                lq7.e().o();
                qfbVar.m();
                Runnable runnable2 = qfbVar.R;
                if (runnable2 != null) {
                    runnable2.run();
                    qfbVar.R = null;
                }
                qfbVar.r.invalidate();
                qfbVar.i0.invalidate();
                break;
        }
    }
}
