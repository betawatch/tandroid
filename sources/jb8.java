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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class jb8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jb8(Object obj, byte b) {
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
                ((ao8) obj).m1 = null;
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
                TextView[] textViewArr = ((kb8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                break;
            case 1:
                cd8 cd8Var = (cd8) this.b;
                if (animator.equals(cd8Var.n)) {
                    cd8Var.n = null;
                    break;
                }
                break;
            case 2:
                md8 md8Var = (md8) ((y87) this.b).b;
                if (animator.equals(md8Var.d)) {
                    md8Var.d = null;
                    break;
                }
                break;
            case 3:
                ol.e3(((md8) this.b).e, 1000L);
                break;
            case 4:
                pe8 pe8Var = (pe8) this.b;
                re8 re8Var = pe8Var.x0;
                re8Var.r = null;
                boolean z = re8Var.x;
                qe8[] qe8VarArr = re8Var.n;
                if (z) {
                    qe8VarArr[1].setVisibility(8);
                } else {
                    qe8 qe8Var = qe8VarArr[0];
                    qe8VarArr[0] = qe8VarArr[1];
                    qe8VarArr[1] = qe8Var;
                    qe8Var.setVisibility(8);
                    re8Var.e = re8Var.n[0].e == re8Var.h.getFirstTabId();
                    re8Var.h.i(1.0f, re8Var.n[0].e);
                }
                re8Var.s = false;
                pe8Var.s0 = false;
                pe8Var.r0 = false;
                aVar = ((e) re8Var).actionBar;
                aVar.setEnabled(true);
                re8Var.h.setEnabled(true);
                break;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) ((v5) this.b).c;
                if (photoViewer.B2 != null) {
                    u58 u58Var = new u58(this, (byte) 18);
                    photoViewer.I2 = u58Var;
                    ol.e3(u58Var, 860L);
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
                m16 m16Var = photoViewer2.L1;
                if (m16Var != null) {
                    m16Var.b(photoViewer2.t4 != 3);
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
                m16 m16Var2 = photoViewer3.L1;
                if (m16Var2 != null) {
                    m16Var2.b(photoViewer3.t4 != 3);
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
                ((PhotoViewer) ((kh8) this.b).q0).y3[0].setTag(null);
                break;
            case 9:
                ((lh8) this.b).d.U1.k0 = 1.0f;
                break;
            case 10:
                PhotoViewer photoViewer4 = ((lh8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                break;
            case 11:
                ol.d3(new u58(this, (byte) 20));
                break;
            case 12:
                PhotoViewer photoViewer5 = ((gh8) this.b).c;
                if (animator.equals(photoViewer5.a8)) {
                    photoViewer5.a8 = null;
                    break;
                }
                break;
            case 13:
                fi8 fi8Var = (fi8) this.b;
                if (fi8Var.e == animator) {
                    fi8Var.c[1].setVisibility(8);
                    fi8Var.e = null;
                    break;
                }
                break;
            case 14:
                hj8 hj8Var = (hj8) this.b;
                if (hj8Var.C != null) {
                    hj8Var.C = null;
                    hj8Var.c();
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
                lo8 lo8Var = (lo8) this.b;
                lo8Var.f = false;
                lo8Var.G = null;
                break;
            case 18:
                tp8 tp8Var = (tp8) this.b;
                tp8Var.s = tp8Var.r ? 1.0f : 0.0f;
                tp8Var.e();
                break;
            case 19:
                super.onAnimationEnd(animator);
                ((nr8) this.b).x = null;
                break;
            case 20:
                super.onAnimationEnd(animator);
                gt8 gt8Var = (gt8) this.b;
                if (gt8Var.getParent() != null) {
                    ((ViewGroup) gt8Var.getParent()).removeView(gt8Var);
                    break;
                }
                break;
            case 21:
                jqc jqcVar = (jqc) this.b;
                if (!jqcVar.a) {
                    jqcVar.W.w.T = true;
                    jqcVar.W.w.invalidate();
                    break;
                }
                break;
            case 22:
                ((uv8) this.b).b.V5 = null;
                break;
            case 23:
                gx8 gx8Var = (gx8) this.b;
                if (!gx8Var.F) {
                    gx8Var.setVisibility(8);
                    break;
                }
                break;
            case 24:
                i09 i09Var = (i09) this.b;
                if (animator.equals(i09Var.d)) {
                    i09Var.d = null;
                    break;
                }
                break;
            case 25:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                qv8 qv8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                qv8Var.S = 1.0f;
                qv8Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 26:
                ((p39) this.b).b();
                break;
            case 27:
                ((x89) this.b).h.setVisibility(8);
                break;
            case 28:
                ((Runnable) this.b).run();
                break;
            default:
                ((x99) this.b).y.c();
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
                ((gx8) obj).setVisibility(0);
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
