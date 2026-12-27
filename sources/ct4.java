// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ct4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ct4(Object obj, float f, Runnable runnable, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = runnable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ma8 ma8Var;
        udb udbVar;
        byte b = this.a;
        Runnable runnable = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ft4 ft4Var = (ft4) obj;
                ft4Var.h = f;
                ft4Var.i();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                al5 al5Var = (al5) obj;
                al5Var.h = f;
                al5Var.a.invalidate();
                zk5 zk5Var = (zk5) runnable;
                if (zk5Var != null) {
                    zk5Var.run();
                    break;
                }
                break;
            case 2:
                oa8 oa8Var = (oa8) obj;
                oa8Var.n = f;
                oa8Var.invalidate();
                if (animator == oa8Var.r && (ma8Var = (ma8) runnable) != null) {
                    ma8Var.run();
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
                    bo8 bo8Var = photoViewer.G1;
                    l83 l83Var = bo8Var.c;
                    if (l83Var != null) {
                        l83Var.b(0.0f);
                        l83Var.setRotated(false);
                    }
                    boolean m = bo8Var.b.m(f);
                    ImageView imageView = photoViewer.f1;
                    if (m) {
                        hrd.s(imageView, fqd.ig, photoViewer.z2, PorterDuff.Mode.MULTIPLY);
                    } else {
                        imageView.setColorFilter((ColorFilter) null);
                    }
                }
                x07 x07Var = photoViewer.Z4.c;
                if (x07Var != null) {
                    x07Var.b = 0.0f;
                    x07Var.a = 0.0f;
                    x07Var.f = 1.0f;
                    x07Var.e = 1.0f;
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 4:
                vdb vdbVar = (vdb) obj;
                vdbVar.H = f;
                vdbVar.invalidate();
                if (animator == vdbVar.I && (udbVar = (udb) runnable) != null) {
                    udbVar.run();
                    break;
                }
                break;
            default:
                nub nubVar = (nub) obj;
                nubVar.P = null;
                nubVar.M = f;
                nubVar.i();
                nubVar.r.invalidate();
                nubVar.n.invalidate();
                runnable.run();
                nubVar.T.e();
                q28.e().k(q28.m1, 512);
                q28.e().o();
                nubVar.m();
                Runnable runnable2 = nubVar.U;
                if (runnable2 != null) {
                    runnable2.run();
                    nubVar.U = null;
                }
                nubVar.r.invalidate();
                nubVar.l0.invalidate();
                break;
        }
    }
}
