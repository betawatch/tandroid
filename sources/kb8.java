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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class kb8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kb8(Object obj, byte b) {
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
                ((bo8) obj).m1 = null;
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
                TextView[] textViewArr = ((lb8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                break;
            case 1:
                dd8 dd8Var = (dd8) this.b;
                if (animator.equals(dd8Var.n)) {
                    dd8Var.n = null;
                    break;
                }
                break;
            case 2:
                nd8 nd8Var = (nd8) ((z87) this.b).b;
                if (animator.equals(nd8Var.d)) {
                    nd8Var.d = null;
                    break;
                }
                break;
            case 3:
                ol.e3(((nd8) this.b).e, 1000L);
                break;
            case 4:
                qe8 qe8Var = (qe8) this.b;
                se8 se8Var = qe8Var.x0;
                se8Var.r = null;
                boolean z = se8Var.x;
                re8[] re8VarArr = se8Var.n;
                if (z) {
                    re8VarArr[1].setVisibility(8);
                } else {
                    re8 re8Var = re8VarArr[0];
                    re8VarArr[0] = re8VarArr[1];
                    re8VarArr[1] = re8Var;
                    re8Var.setVisibility(8);
                    se8Var.e = se8Var.n[0].e == se8Var.h.getFirstTabId();
                    se8Var.h.i(1.0f, se8Var.n[0].e);
                }
                se8Var.s = false;
                qe8Var.s0 = false;
                qe8Var.r0 = false;
                aVar = ((e) se8Var).actionBar;
                aVar.setEnabled(true);
                se8Var.h.setEnabled(true);
                break;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) ((v5) this.b).c;
                if (photoViewer.B2 != null) {
                    v58 v58Var = new v58(this, (byte) 18);
                    photoViewer.I2 = v58Var;
                    ol.e3(v58Var, 860L);
                    break;
                }
                break;
            case 6:
                t tVar = (t) this.b;
                PhotoViewer photoViewer2 = tVar.b;
                a63 a63Var = photoViewer2.D1.b;
                a63Var.q();
                CropAreaView cropAreaView = a63Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.D1.b.K = true;
                photoViewer2.o6 = null;
                photoViewer2.t4 = tVar.a;
                photoViewer2.d0().M.b(photoViewer2.t4 != 0);
                n16 n16Var = photoViewer2.L1;
                if (n16Var != null) {
                    n16Var.b(photoViewer2.t4 != 3);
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
                n16 n16Var2 = photoViewer3.L1;
                if (n16Var2 != null) {
                    n16Var2.b(photoViewer3.t4 != 3);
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
                ((PhotoViewer) ((lh8) this.b).q0).y3[0].setTag(null);
                break;
            case 9:
                ((mh8) this.b).d.U1.k0 = 1.0f;
                break;
            case 10:
                PhotoViewer photoViewer4 = ((mh8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                break;
            case 11:
                ol.d3(new v58(this, (byte) 20));
                break;
            case 12:
                PhotoViewer photoViewer5 = ((hh8) this.b).c;
                if (animator.equals(photoViewer5.a8)) {
                    photoViewer5.a8 = null;
                    break;
                }
                break;
            case 13:
                gi8 gi8Var = (gi8) this.b;
                if (gi8Var.e == animator) {
                    gi8Var.c[1].setVisibility(8);
                    gi8Var.e = null;
                    break;
                }
                break;
            case 14:
                ij8 ij8Var = (ij8) this.b;
                if (ij8Var.C != null) {
                    ij8Var.C = null;
                    ij8Var.c();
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
                mo8 mo8Var = (mo8) this.b;
                mo8Var.f = false;
                mo8Var.G = null;
                break;
            case 18:
                up8 up8Var = (up8) this.b;
                up8Var.s = up8Var.r ? 1.0f : 0.0f;
                up8Var.e();
                break;
            case 19:
                super.onAnimationEnd(animator);
                ((or8) this.b).x = null;
                break;
            case 20:
                super.onAnimationEnd(animator);
                ht8 ht8Var = (ht8) this.b;
                if (ht8Var.getParent() != null) {
                    ((ViewGroup) ht8Var.getParent()).removeView(ht8Var);
                    break;
                }
                break;
            case 21:
                kqc kqcVar = (kqc) this.b;
                if (!kqcVar.a) {
                    kqcVar.W.w.T = true;
                    kqcVar.W.w.invalidate();
                    break;
                }
                break;
            case 22:
                ((vv8) this.b).b.V5 = null;
                break;
            case 23:
                hx8 hx8Var = (hx8) this.b;
                if (!hx8Var.F) {
                    hx8Var.setVisibility(8);
                    break;
                }
                break;
            case 24:
                j09 j09Var = (j09) this.b;
                if (animator.equals(j09Var.d)) {
                    j09Var.d = null;
                    break;
                }
                break;
            case 25:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                rv8 rv8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                rv8Var.S = 1.0f;
                rv8Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 26:
                ((q39) this.b).b();
                break;
            case 27:
                ((y89) this.b).h.setVisibility(8);
                break;
            case 28:
                ((Runnable) this.b).run();
                break;
            default:
                ((y99) this.b).y.c();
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
                ((hx8) obj).setVisibility(0);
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
