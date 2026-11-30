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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sb8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sb8(Object obj, byte b) {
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
                ((gm8) obj).q1 = null;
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
                tb8 tb8Var = (tb8) ((wk7) this.b).b;
                if (animator.equals(tb8Var.d)) {
                    tb8Var.d = null;
                    break;
                }
                break;
            case 1:
                hl.e3(((tb8) this.b).e, 1000L);
                break;
            case 2:
                wc8 wc8Var = (wc8) this.b;
                yc8 yc8Var = wc8Var.t0;
                yc8Var.r = null;
                boolean z = yc8Var.x;
                xc8[] xc8VarArr = yc8Var.n;
                if (z) {
                    xc8VarArr[1].setVisibility(8);
                } else {
                    xc8 xc8Var = xc8VarArr[0];
                    xc8VarArr[0] = xc8VarArr[1];
                    xc8VarArr[1] = xc8Var;
                    xc8Var.setVisibility(8);
                    yc8Var.e = yc8Var.n[0].b == yc8Var.h.getFirstTabId();
                    yc8Var.h.i(1.0f, yc8Var.n[0].b);
                }
                yc8Var.s = false;
                wc8Var.o0 = false;
                wc8Var.n0 = false;
                aVar = ((e) yc8Var).actionBar;
                aVar.setEnabled(true);
                yc8Var.h.setEnabled(true);
                break;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) ((v5) this.b).c;
                if (photoViewer.B2 != null) {
                    a68 a68Var = new a68(this, (byte) 15);
                    photoViewer.I2 = a68Var;
                    hl.e3(a68Var, 860L);
                    break;
                }
                break;
            case 4:
                t tVar = (t) this.b;
                PhotoViewer photoViewer2 = tVar.b;
                m43 m43Var = photoViewer2.D1.b;
                m43Var.q();
                CropAreaView cropAreaView = m43Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.D1.b.K = true;
                photoViewer2.o6 = null;
                photoViewer2.t4 = tVar.a;
                photoViewer2.d0().M.b(photoViewer2.t4 != 0);
                vz5 vz5Var = photoViewer2.L1;
                if (vz5Var != null) {
                    vz5Var.b(photoViewer2.t4 != 3);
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
                photoViewer3.d0().M.b(photoViewer3.t4 != 0);
                vz5 vz5Var2 = photoViewer3.L1;
                if (vz5Var2 != null) {
                    vz5Var2.b(photoViewer3.t4 != 3);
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
                ((PhotoViewer) ((qf8) this.b).q0).y3[0].setTag(null);
                break;
            case 7:
                ((rf8) this.b).d.U1.k0 = 1.0f;
                break;
            case 8:
                PhotoViewer photoViewer4 = ((rf8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                break;
            case 9:
                hl.d3(new a68(this, (byte) 17));
                break;
            case 10:
                PhotoViewer photoViewer5 = ((mf8) this.b).c;
                if (animator.equals(photoViewer5.a8)) {
                    photoViewer5.a8 = null;
                    break;
                }
                break;
            case 11:
                lg8 lg8Var = (lg8) this.b;
                if (lg8Var.e == animator) {
                    lg8Var.c[1].setVisibility(8);
                    lg8Var.e = null;
                    break;
                }
                break;
            case 12:
                nh8 nh8Var = (nh8) this.b;
                if (nh8Var.C != null) {
                    nh8Var.C = null;
                    nh8Var.c();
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
                rm8 rm8Var = (rm8) this.b;
                rm8Var.f = false;
                rm8Var.G = null;
                break;
            case 16:
                zn8 zn8Var = (zn8) this.b;
                zn8Var.s = zn8Var.r ? 1.0f : 0.0f;
                zn8Var.e();
                break;
            case 17:
                super.onAnimationEnd(animator);
                ((up8) this.b).x = null;
                break;
            case 18:
                super.onAnimationEnd(animator);
                nr8 nr8Var = (nr8) this.b;
                if (nr8Var.getParent() != null) {
                    ((ViewGroup) nr8Var.getParent()).removeView(nr8Var);
                    break;
                }
                break;
            case 19:
                hoc hocVar = (hoc) this.b;
                if (!hocVar.a) {
                    hocVar.W.w.T = true;
                    hocVar.W.w.invalidate();
                    break;
                }
                break;
            case 20:
                ((au8) this.b).b.V5 = null;
                break;
            case 21:
                mv8 mv8Var = (mv8) this.b;
                if (!mv8Var.F) {
                    mv8Var.setVisibility(8);
                    break;
                }
                break;
            case 22:
                oy8 oy8Var = (oy8) this.b;
                if (animator.equals(oy8Var.d)) {
                    oy8Var.d = null;
                    break;
                }
                break;
            case 23:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                wt8 wt8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                wt8Var.S = 1.0f;
                wt8Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 24:
                ((v19) this.b).b();
                break;
            case 25:
                ((c79) this.b).h.setVisibility(8);
                break;
            case 26:
                ((Runnable) this.b).run();
                break;
            case 27:
                ((d89) this.b).y.c();
                break;
            case 28:
                ra9 ra9Var = (ra9) this.b;
                View view = ra9Var.b1;
                if (view != null) {
                    view.setVisibility(8);
                }
                if (ra9Var.f1()) {
                    ra9Var.invalidate();
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                ((tn9) this.b).w = null;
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
                ((mv8) obj).setVisibility(0);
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
