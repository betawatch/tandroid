// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.t;
import org.telegram.ui.u;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class la8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ la8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ((PhotoViewer) ((v5) obj).c).B2 = null;
                break;
            case 13:
                ((wk8) obj).q1 = null;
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
                ma8 ma8Var = (ma8) ((uj7) this.b).b;
                if (animator.equals(ma8Var.d)) {
                    ma8Var.d = null;
                    break;
                }
                break;
            case 1:
                gl.e3(((ma8) this.b).e, 1000L);
                break;
            case 2:
                pb8 pb8Var = (pb8) this.b;
                rb8 rb8Var = pb8Var.n0;
                rb8Var.r = null;
                boolean z = rb8Var.x;
                qb8[] qb8VarArr = rb8Var.n;
                if (z) {
                    qb8VarArr[1].setVisibility(8);
                } else {
                    qb8 qb8Var = qb8VarArr[0];
                    qb8VarArr[0] = qb8VarArr[1];
                    qb8VarArr[1] = qb8Var;
                    qb8Var.setVisibility(8);
                    rb8Var.e = rb8Var.n[0].b == rb8Var.h.getFirstTabId();
                    rb8Var.h.i(1.0f, rb8Var.n[0].b);
                }
                rb8Var.s = false;
                pb8Var.i0 = false;
                pb8Var.h0 = false;
                aVar = ((e) rb8Var).actionBar;
                aVar.setEnabled(true);
                rb8Var.h.setEnabled(true);
                break;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) ((v5) this.b).c;
                if (photoViewer.B2 != null) {
                    h58 h58Var = new h58(this, (byte) 14);
                    photoViewer.I2 = h58Var;
                    gl.e3(h58Var, 860L);
                    break;
                }
                break;
            case 4:
                t tVar = (t) this.b;
                PhotoViewer photoViewer2 = tVar.b;
                k43 k43Var = photoViewer2.D1.b;
                k43Var.q();
                CropAreaView cropAreaView = k43Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.D1.b.K = true;
                photoViewer2.o6 = null;
                photoViewer2.t4 = tVar.a;
                photoViewer2.c0().M.b(photoViewer2.t4 != 0);
                sy5 sy5Var = photoViewer2.L1;
                if (sy5Var != null) {
                    sy5Var.b(photoViewer2.t4 != 3);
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
            case 5:
                u uVar = (u) this.b;
                PhotoViewer photoViewer3 = uVar.b;
                photoViewer3.J1.j0.setVisibility(0);
                photoViewer3.o6 = null;
                photoViewer3.t4 = uVar.a;
                photoViewer3.c0().M.b(photoViewer3.t4 != 0);
                sy5 sy5Var2 = photoViewer3.L1;
                if (sy5Var2 != null) {
                    sy5Var2.b(photoViewer3.t4 != 3);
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
            case 6:
                ((PhotoViewer) ((ie8) this.b).q0).y3[0].setTag(null);
                break;
            case 7:
                ((je8) this.b).d.U1.k0 = 1.0f;
                break;
            case 8:
                PhotoViewer photoViewer4 = ((je8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                break;
            case 9:
                gl.d3(new h58(this, (byte) 16));
                break;
            case 10:
                PhotoViewer photoViewer5 = ((ee8) this.b).c;
                if (animator.equals(photoViewer5.Z7)) {
                    photoViewer5.Z7 = null;
                    break;
                }
                break;
            case 11:
                df8 df8Var = (df8) this.b;
                if (df8Var.e == animator) {
                    df8Var.c[1].setVisibility(8);
                    df8Var.e = null;
                    break;
                }
                break;
            case 12:
                fg8 fg8Var = (fg8) this.b;
                if (fg8Var.C != null) {
                    fg8Var.C = null;
                    fg8Var.c();
                    break;
                }
                break;
            case 13:
                break;
            case 14:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                Runnable runnable = popupNotificationActivity.Z;
                if (runnable != null) {
                    runnable.run();
                    popupNotificationActivity.Z = null;
                    break;
                }
                break;
            case 15:
                hl8 hl8Var = (hl8) this.b;
                hl8Var.f = false;
                hl8Var.G = null;
                break;
            case 16:
                rm8 rm8Var = (rm8) this.b;
                rm8Var.s = rm8Var.r ? 1.0f : 0.0f;
                rm8Var.e();
                break;
            case 17:
                super.onAnimationEnd(animator);
                ((mo8) this.b).x = null;
                break;
            case 18:
                super.onAnimationEnd(animator);
                fq8 fq8Var = (fq8) this.b;
                if (fq8Var.getParent() != null) {
                    ((ViewGroup) fq8Var.getParent()).removeView(fq8Var);
                    break;
                }
                break;
            case 19:
                ymc ymcVar = (ymc) this.b;
                if (!ymcVar.a) {
                    ymcVar.W.w.T = true;
                    ymcVar.W.w.invalidate();
                    break;
                }
                break;
            case 20:
                ((rs8) this.b).b.V5 = null;
                break;
            case 21:
                du8 du8Var = (du8) this.b;
                if (!du8Var.F) {
                    du8Var.setVisibility(8);
                    break;
                }
                break;
            case 22:
                fx8 fx8Var = (fx8) this.b;
                if (animator.equals(fx8Var.d)) {
                    fx8Var.d = null;
                    break;
                }
                break;
            case 23:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                ns8 ns8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                ns8Var.S = 1.0f;
                ns8Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 24:
                ((m09) this.b).b();
                break;
            case 25:
                ((w59) this.b).h.setVisibility(8);
                break;
            case 26:
                ((Runnable) this.b).run();
                break;
            case 27:
                ((x69) this.b).y.c();
                break;
            case 28:
                l99 l99Var = (l99) this.b;
                View view = l99Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (l99Var.f1()) {
                    l99Var.invalidate();
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                ((mm9) this.b).w = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                PhotoViewer photoViewer = ((t) obj).b;
                photoViewer.V0.setVisibility(0);
                photoViewer.D1.setVisibility(0);
                break;
            case 5:
                break;
            case 21:
                ((du8) obj).setVisibility(0);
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
