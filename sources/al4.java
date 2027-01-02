// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class al4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ Object d;

    public /* synthetic */ al4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        my7 my7Var;
        ota otaVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                dl4 dl4Var = (dl4) obj;
                dl4Var.h = f;
                dl4Var.i();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                ib5 ib5Var = (ib5) obj;
                ib5Var.h = f;
                ib5Var.a.invalidate();
                hb5 hb5Var = (hb5) runnable;
                if (hb5Var != null) {
                    hb5Var.run();
                    break;
                }
                break;
            case 2:
                oy7 oy7Var = (oy7) obj;
                oy7Var.n = f;
                oy7Var.invalidate();
                if (animator == oy7Var.r && (my7Var = (my7) runnable) != null) {
                    my7Var.run();
                    break;
                }
                break;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                photoViewer.r6 = null;
                photoViewer.h6 = 0.0f;
                photoViewer.d6 = 0.0f;
                photoViewer.i6 = 0.0f;
                float A1 = photoViewer.A1(false);
                photoViewer.g6 = A1;
                photoViewer.c6 = A1;
                photoViewer.i0.invalidate();
                CropAreaView cropAreaView = photoViewer.G1.b.a;
                float A12 = photoViewer.A1(false);
                cropAreaView.r0 = 0.0f;
                cropAreaView.s0 = A12;
                cropAreaView.t0 = 0.0f;
                cropAreaView.u0 = 0.0f;
                cropAreaView.invalidate();
                photoViewer.G1.c.setRotated(false);
                if (Math.abs(f) > 0.0f) {
                    xa8 xa8Var = photoViewer.G1;
                    z23 z23Var = xa8Var.c;
                    if (z23Var != null) {
                        z23Var.b(0.0f);
                        z23Var.setRotated(false);
                    }
                    boolean m = xa8Var.b.m(f);
                    ImageView imageView = photoViewer.f1;
                    if (m) {
                        fwe.s(imageView, eve.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                op6 op6Var = (op6) photoViewer.Z4.d;
                if (op6Var != null) {
                    op6Var.b = 0.0f;
                    op6Var.a = 0.0f;
                    op6Var.f = 1.0f;
                    op6Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 4:
                pta ptaVar = (pta) obj;
                ptaVar.H = f;
                ptaVar.invalidate();
                if (animator == ptaVar.I && (otaVar = (ota) runnable) != null) {
                    otaVar.run();
                    break;
                }
                break;
            default:
                e9b e9bVar = (e9b) obj;
                e9bVar.P = null;
                e9bVar.M = f;
                e9bVar.i();
                e9bVar.r.invalidate();
                e9bVar.n.invalidate();
                runnable.run();
                e9bVar.T.e();
                jq7.e().k(jq7.m1, 512);
                jq7.e().o();
                e9bVar.m();
                Runnable runnable2 = e9bVar.U;
                if (runnable2 != null) {
                    runnable2.run();
                    e9bVar.U = null;
                }
                e9bVar.r.invalidate();
                e9bVar.l0.invalidate();
                break;
        }
    }
}
