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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ta8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ta8(Object obj, byte b) {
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
                ((ln8) obj).m1 = null;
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
                TextView[] textViewArr = ((ua8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                break;
            case 1:
                mc8 mc8Var = (mc8) this.b;
                if (animator.equals(mc8Var.n)) {
                    mc8Var.n = null;
                    break;
                }
                break;
            case 2:
                wc8 wc8Var = (wc8) ((g87) this.b).b;
                if (animator.equals(wc8Var.d)) {
                    wc8Var.d = null;
                    break;
                }
                break;
            case 3:
                gl.e3(((wc8) this.b).e, 1000L);
                break;
            case 4:
                zd8 zd8Var = (zd8) this.b;
                be8 be8Var = zd8Var.t0;
                be8Var.r = null;
                boolean z = be8Var.x;
                ae8[] ae8VarArr = be8Var.n;
                if (z) {
                    ae8VarArr[1].setVisibility(8);
                } else {
                    ae8 ae8Var = ae8VarArr[0];
                    ae8VarArr[0] = ae8VarArr[1];
                    ae8VarArr[1] = ae8Var;
                    ae8Var.setVisibility(8);
                    be8Var.e = be8Var.n[0].e == be8Var.h.getFirstTabId();
                    be8Var.h.i(1.0f, be8Var.n[0].e);
                }
                be8Var.s = false;
                zd8Var.o0 = false;
                zd8Var.n0 = false;
                aVar = ((e) be8Var).actionBar;
                aVar.setEnabled(true);
                be8Var.h.setEnabled(true);
                break;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) ((v5) this.b).c;
                if (photoViewer.B2 != null) {
                    a78 a78Var = new a78(this, (byte) 16);
                    photoViewer.I2 = a78Var;
                    gl.e3(a78Var, 860L);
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
                t06 t06Var = photoViewer2.L1;
                if (t06Var != null) {
                    t06Var.b(photoViewer2.t4 != 3);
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
                t06 t06Var2 = photoViewer3.L1;
                if (t06Var2 != null) {
                    t06Var2.b(photoViewer3.t4 != 3);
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
                ((PhotoViewer) ((ug8) this.b).q0).y3[0].setTag(null);
                break;
            case 9:
                ((vg8) this.b).d.U1.k0 = 1.0f;
                break;
            case 10:
                PhotoViewer photoViewer4 = ((vg8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                break;
            case 11:
                gl.d3(new a78(this, (byte) 18));
                break;
            case 12:
                PhotoViewer photoViewer5 = ((qg8) this.b).c;
                if (animator.equals(photoViewer5.a8)) {
                    photoViewer5.a8 = null;
                    break;
                }
                break;
            case 13:
                ph8 ph8Var = (ph8) this.b;
                if (ph8Var.e == animator) {
                    ph8Var.c[1].setVisibility(8);
                    ph8Var.e = null;
                    break;
                }
                break;
            case 14:
                ri8 ri8Var = (ri8) this.b;
                if (ri8Var.C != null) {
                    ri8Var.C = null;
                    ri8Var.c();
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
                wn8 wn8Var = (wn8) this.b;
                wn8Var.f = false;
                wn8Var.G = null;
                break;
            case 18:
                ep8 ep8Var = (ep8) this.b;
                ep8Var.s = ep8Var.r ? 1.0f : 0.0f;
                ep8Var.e();
                break;
            case 19:
                super.onAnimationEnd(animator);
                ((yq8) this.b).x = null;
                break;
            case 20:
                super.onAnimationEnd(animator);
                rs8 rs8Var = (rs8) this.b;
                if (rs8Var.getParent() != null) {
                    ((ViewGroup) rs8Var.getParent()).removeView(rs8Var);
                    break;
                }
                break;
            case 21:
                mpc mpcVar = (mpc) this.b;
                if (!mpcVar.a) {
                    mpcVar.W.w.T = true;
                    mpcVar.W.w.invalidate();
                    break;
                }
                break;
            case 22:
                ((ev8) this.b).b.V5 = null;
                break;
            case 23:
                pw8 pw8Var = (pw8) this.b;
                if (!pw8Var.F) {
                    pw8Var.setVisibility(8);
                    break;
                }
                break;
            case 24:
                rz8 rz8Var = (rz8) this.b;
                if (animator.equals(rz8Var.d)) {
                    rz8Var.d = null;
                    break;
                }
                break;
            case 25:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                av8 av8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                av8Var.S = 1.0f;
                av8Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 26:
                ((y29) this.b).b();
                break;
            case 27:
                ((f89) this.b).h.setVisibility(8);
                break;
            case 28:
                ((Runnable) this.b).run();
                break;
            default:
                ((f99) this.b).y.c();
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
                ((pw8) obj).setVisibility(0);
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
