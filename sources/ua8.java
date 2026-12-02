// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.t;
import org.telegram.ui.u;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ua8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ua8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                ((PhotoViewer) ((v5) obj).c).B2 = null;
                break;
            case 15:
                ((mn8) obj).m1 = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        switch (this.a) {
            case 0:
                TextView[] textViewArr = ((va8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                break;
            case 1:
                nc8 nc8Var = (nc8) this.b;
                if (animator.equals(nc8Var.n)) {
                    nc8Var.n = null;
                    break;
                }
                break;
            case 2:
                xc8 xc8Var = (xc8) ((f87) this.b).b;
                if (animator.equals(xc8Var.d)) {
                    xc8Var.d = null;
                    break;
                }
                break;
            case 3:
                gl.e3(((xc8) this.b).e, 1000L);
                break;
            case 4:
                ae8 ae8Var = (ae8) this.b;
                ce8 ce8Var = ae8Var.t0;
                ce8Var.r = null;
                boolean z = ce8Var.x;
                be8[] be8VarArr = ce8Var.n;
                if (z) {
                    be8VarArr[1].setVisibility(8);
                } else {
                    be8 be8Var = be8VarArr[0];
                    be8VarArr[0] = be8VarArr[1];
                    be8VarArr[1] = be8Var;
                    be8Var.setVisibility(8);
                    ce8Var.e = ce8Var.n[0].e == ce8Var.h.getFirstTabId();
                    ce8Var.h.i(1.0f, ce8Var.n[0].e);
                }
                ce8Var.s = false;
                ae8Var.o0 = false;
                ae8Var.n0 = false;
                aVar = ((e) ce8Var).actionBar;
                aVar.setEnabled(true);
                ce8Var.h.setEnabled(true);
                break;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) ((v5) this.b).c;
                if (photoViewer.B2 != null) {
                    f58 f58Var = new f58(this, (byte) 19);
                    photoViewer.I2 = f58Var;
                    gl.e3(f58Var, 860L);
                    break;
                }
                break;
            case 6:
                t tVar = (t) this.b;
                PhotoViewer photoViewer2 = tVar.b;
                h53 h53Var = photoViewer2.D1.b;
                h53Var.q();
                CropAreaView cropAreaView = h53Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.D1.b.K = true;
                photoViewer2.o6 = null;
                photoViewer2.t4 = tVar.a;
                photoViewer2.d0().M.b(photoViewer2.t4 != 0);
                s06 s06Var = photoViewer2.L1;
                if (s06Var != null) {
                    s06Var.b(photoViewer2.t4 != 3);
                }
                if (photoViewer2.t4 != 3) {
                    photoViewer2.Y5 = 0.0f;
                }
                photoViewer2.n6 = -1;
                photoViewer2.d6 = 1.0f;
                photoViewer2.Z5 = 1.0f;
                photoViewer2.b6 = 0.0f;
                photoViewer2.c6 = 0.0f;
                photoViewer2.I2(1.0f);
                photoViewer2.u2 = true;
                photoViewer2.f0.invalidate();
                break;
            case 7:
                u uVar = (u) this.b;
                PhotoViewer photoViewer3 = uVar.b;
                photoViewer3.J1.j0.setVisibility(0);
                photoViewer3.o6 = null;
                photoViewer3.t4 = uVar.a;
                photoViewer3.d0().M.b(photoViewer3.t4 != 0);
                s06 s06Var2 = photoViewer3.L1;
                if (s06Var2 != null) {
                    s06Var2.b(photoViewer3.t4 != 3);
                }
                if (photoViewer3.t4 != 3) {
                    photoViewer3.Y5 = 0.0f;
                }
                photoViewer3.n6 = -1;
                photoViewer3.d6 = 1.0f;
                photoViewer3.Z5 = 1.0f;
                photoViewer3.b6 = 0.0f;
                photoViewer3.c6 = 0.0f;
                photoViewer3.I2(1.0f);
                photoViewer3.u2 = true;
                photoViewer3.f0.invalidate();
                break;
            case 8:
                ((PhotoViewer) ((vg8) this.b).q0).y3[0].setTag(null);
                break;
            case 9:
                ((wg8) this.b).d.U1.k0 = 1.0f;
                break;
            case 10:
                PhotoViewer photoViewer4 = ((wg8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                break;
            case 11:
                gl.d3(new f58(this, (byte) 21));
                break;
            case 12:
                PhotoViewer photoViewer5 = ((rg8) this.b).c;
                if (animator.equals(photoViewer5.a8)) {
                    photoViewer5.a8 = null;
                    break;
                }
                break;
            case 13:
                qh8 qh8Var = (qh8) this.b;
                if (qh8Var.e == animator) {
                    qh8Var.c[1].setVisibility(8);
                    qh8Var.e = null;
                    break;
                }
                break;
            case 14:
                si8 si8Var = (si8) this.b;
                if (si8Var.C != null) {
                    si8Var.C = null;
                    si8Var.c();
                    break;
                }
                break;
            case 15:
                break;
            case 16:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                Runnable runnable = popupNotificationActivity.Z;
                if (runnable != null) {
                    runnable.run();
                    popupNotificationActivity.Z = null;
                    break;
                }
                break;
            case 17:
                xn8 xn8Var = (xn8) this.b;
                xn8Var.f = false;
                xn8Var.G = null;
                break;
            case 18:
                fp8 fp8Var = (fp8) this.b;
                fp8Var.s = fp8Var.r ? 1.0f : 0.0f;
                fp8Var.e();
                break;
            case 19:
                super.onAnimationEnd(animator);
                ((zq8) this.b).x = null;
                break;
            case 20:
                super.onAnimationEnd(animator);
                ss8 ss8Var = (ss8) this.b;
                if (ss8Var.getParent() != null) {
                    ((ViewGroup) ss8Var.getParent()).removeView(ss8Var);
                    break;
                }
                break;
            case 21:
                ppc ppcVar = (ppc) this.b;
                if (!ppcVar.a) {
                    ppcVar.W.w.T = true;
                    ppcVar.W.w.invalidate();
                    break;
                }
                break;
            case 22:
                ((fv8) this.b).b.V5 = null;
                break;
            case 23:
                qw8 qw8Var = (qw8) this.b;
                if (!qw8Var.F) {
                    qw8Var.setVisibility(8);
                    break;
                }
                break;
            case 24:
                sz8 sz8Var = (sz8) this.b;
                if (animator.equals(sz8Var.d)) {
                    sz8Var.d = null;
                    break;
                }
                break;
            case 25:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                bv8 bv8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                bv8Var.S = 1.0f;
                bv8Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 26:
                ((z29) this.b).b();
                break;
            case 27:
                ((g89) this.b).h.setVisibility(8);
                break;
            case 28:
                ((Runnable) this.b).run();
                break;
            default:
                ((h99) this.b).y.c();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                PhotoViewer photoViewer = ((t) obj).b;
                photoViewer.V0.setVisibility(0);
                photoViewer.D1.setVisibility(0);
                break;
            case 7:
                break;
            case 23:
                ((qw8) obj).setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
