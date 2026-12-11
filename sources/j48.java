// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.t;
import org.telegram.ui.u;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class j48 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j48(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                ((PhotoViewer) ((hj8) obj).c).B2 = null;
                break;
            case 21:
                ((mq8) obj).m1 = null;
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
                super.onAnimationEnd(animator);
                k48 k48Var = (k48) this.b;
                ImageView imageView = k48Var.c;
                k48Var.c = k48Var.d;
                k48Var.d = imageView;
                imageView.bringToFront();
                k48Var.d.setVisibility(8);
                k48Var.h = null;
                break;
            case 1:
                q68 q68Var = (q68) this.b;
                q68Var.T = null;
                q68Var.r.setText("");
                l68 l68Var = q68Var.s;
                int i = l68.n;
                l68Var.b(false);
                q68Var.setVisibility(8);
                q68Var.b0 = 0.0f;
                q68Var.h(0.0f);
                q68Var.setAlpha(0.0f);
                q68Var.j();
                break;
            case 2:
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.start();
                    break;
                }
                break;
            case 3:
                l68 l68Var2 = (l68) ((og0) this.b).c;
                AnimatorSet animatorSet2 = (AnimatorSet) l68Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    l68Var2.e = null;
                    break;
                }
                break;
            case 4:
                sb8 sb8Var = (sb8) this.b;
                pi1 pi1Var = sb8Var.Y;
                if (pi1Var != null) {
                    if (pi1Var.getParent() != null) {
                        ((ViewGroup) sb8Var.Y.getParent()).removeView(sb8Var.Y);
                    }
                    sb8Var.Y = null;
                }
                sb8Var.a0 = null;
                super.onAnimationEnd(animator);
                break;
            case 5:
                sc8 sc8Var = (sc8) this.b;
                zd8 zd8Var = sc8Var.b8;
                zd8Var.invalidate();
                sc8Var.setAnimatedTop(0);
                zd8Var.v2 = true;
                View view = sc8Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    sc8Var.v2.setTranslationY(((1.0f - sc8Var.getTopViewEnterProgress()) * sc8Var.v2.getLayoutParams().height) + sc8Var.I2);
                }
                zd8Var.E1 = null;
                break;
            case 6:
                TextView[] textViewArr = ((wd8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                break;
            case 7:
                of8 of8Var = (of8) this.b;
                if (animator.equals(of8Var.n)) {
                    of8Var.n = null;
                    break;
                }
                break;
            case 8:
                yf8 yf8Var = (yf8) ((ic7) this.b).b;
                if (animator.equals(yf8Var.d)) {
                    yf8Var.d = null;
                    break;
                }
                break;
            case 9:
                am.g3(((yf8) this.b).e, 1000L);
                break;
            case 10:
                bh8 bh8Var = (bh8) this.b;
                dh8 dh8Var = bh8Var.d0;
                dh8Var.r = null;
                boolean z = dh8Var.x;
                ch8[] ch8VarArr = dh8Var.n;
                if (z) {
                    ch8VarArr[1].setVisibility(8);
                } else {
                    ch8 ch8Var = ch8VarArr[0];
                    ch8VarArr[0] = ch8VarArr[1];
                    ch8VarArr[1] = ch8Var;
                    ch8Var.setVisibility(8);
                    dh8Var.e = dh8Var.n[0].e == dh8Var.h.getFirstTabId();
                    dh8Var.h.j(1.0f, dh8Var.n[0].e);
                }
                dh8Var.s = false;
                bh8Var.V = false;
                bh8Var.U = false;
                aVar = ((e) dh8Var).actionBar;
                aVar.setEnabled(true);
                dh8Var.h.setEnabled(true);
                break;
            case 11:
                PhotoViewer photoViewer = (PhotoViewer) ((hj8) this.b).c;
                if (photoViewer.B2 != null) {
                    w48 w48Var = new w48(this, (byte) 25);
                    photoViewer.I2 = w48Var;
                    am.g3(w48Var, 860L);
                    break;
                }
                break;
            case 12:
                t tVar = (t) this.b;
                PhotoViewer photoViewer2 = tVar.b;
                i63 i63Var = photoViewer2.D1.b;
                i63Var.q();
                CropAreaView cropAreaView = i63Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.D1.b.K = true;
                photoViewer2.o6 = null;
                photoViewer2.t4 = tVar.a;
                photoViewer2.d0().M.b(photoViewer2.t4 != 0);
                f36 f36Var = photoViewer2.L1;
                if (f36Var != null) {
                    f36Var.b(photoViewer2.t4 != 3);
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
            case 13:
                u uVar = (u) this.b;
                PhotoViewer photoViewer3 = uVar.b;
                photoViewer3.J1.j0.setVisibility(0);
                photoViewer3.o6 = null;
                photoViewer3.t4 = uVar.a;
                photoViewer3.d0().M.b(photoViewer3.t4 != 0);
                f36 f36Var2 = photoViewer3.L1;
                if (f36Var2 != null) {
                    f36Var2.b(photoViewer3.t4 != 3);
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
            case 14:
                ((PhotoViewer) ((wj8) this.b).q0).y3[0].setTag(null);
                break;
            case 15:
                ((xj8) this.b).d.U1.k0 = 1.0f;
                break;
            case 16:
                PhotoViewer photoViewer4 = ((xj8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                break;
            case 17:
                am.f3(new w48(this, (byte) 27));
                break;
            case 18:
                PhotoViewer photoViewer5 = ((sj8) this.b).c;
                if (animator.equals(photoViewer5.b8)) {
                    photoViewer5.b8 = null;
                    break;
                }
                break;
            case 19:
                tk8 tk8Var = (tk8) this.b;
                if (tk8Var.e == animator) {
                    tk8Var.c[1].setVisibility(8);
                    tk8Var.e = null;
                    break;
                }
                break;
            case 20:
                ul8 ul8Var = (ul8) this.b;
                if (ul8Var.C != null) {
                    ul8Var.C = null;
                    ul8Var.c();
                    break;
                }
                break;
            case 21:
                break;
            case 22:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                Runnable runnable = popupNotificationActivity.Z;
                if (runnable != null) {
                    runnable.run();
                    popupNotificationActivity.Z = null;
                    break;
                }
                break;
            case 23:
                xq8 xq8Var = (xq8) this.b;
                xq8Var.f = false;
                xq8Var.G = null;
                break;
            case 24:
                fs8 fs8Var = (fs8) this.b;
                fs8Var.s = fs8Var.r ? 1.0f : 0.0f;
                fs8Var.e();
                break;
            case 25:
                super.onAnimationEnd(animator);
                ((au8) this.b).x = null;
                break;
            case 26:
                super.onAnimationEnd(animator);
                sv8 sv8Var = (sv8) this.b;
                if (sv8Var.getParent() != null) {
                    ((ViewGroup) sv8Var.getParent()).removeView(sv8Var);
                    break;
                }
                break;
            case 27:
                psc pscVar = (psc) this.b;
                if (!pscVar.a) {
                    pscVar.W.w.T = true;
                    pscVar.W.w.invalidate();
                    break;
                }
                break;
            case 28:
                ((iy8) this.b).b.m6 = null;
                break;
            default:
                vz8 vz8Var = (vz8) this.b;
                if (!vz8Var.F) {
                    vz8Var.setVisibility(8);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                PhotoViewer photoViewer = ((t) obj).b;
                photoViewer.V0.setVisibility(0);
                photoViewer.D1.setVisibility(0);
                break;
            case 13:
                break;
            case 29:
                ((vz8) obj).setVisibility(0);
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
