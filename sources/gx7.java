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
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.q;
import org.telegram.ui.r;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gx7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gx7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                ((PhotoViewer) ((e98) obj).c).E2 = null;
                break;
            case 25:
                ((ir8) obj).p1 = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hx7 hx7Var = (hx7) obj;
                hx7Var.f = 1.0f;
                hx7Var.invalidate();
                break;
            case 1:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (animator.equals(notificationsCustomSettingsActivity.e)) {
                    notificationsCustomSettingsActivity.e = null;
                    break;
                }
                break;
            case 2:
                NumberTextView numberTextView = (NumberTextView) obj;
                numberTextView.d = null;
                numberTextView.b.clear();
                break;
            case 3:
                j48 j48Var = (j48) obj;
                if (animator == j48Var.r) {
                    j48Var.f = j48Var.h;
                    j48Var.h = -1;
                    j48Var.r = null;
                    break;
                }
                break;
            case 4:
                super.onAnimationEnd(animator);
                w58 w58Var = (w58) obj;
                ImageView imageView = w58Var.c;
                w58Var.c = w58Var.d;
                w58Var.d = imageView;
                imageView.bringToFront();
                w58Var.d.setVisibility(8);
                w58Var.h = null;
                break;
            case 5:
                a88 a88Var = (a88) obj;
                a88Var.W = null;
                a88Var.r.setText("");
                v78 v78Var = a88Var.s;
                int i = v78.n;
                v78Var.b(false);
                a88Var.setVisibility(8);
                a88Var.e0 = 0.0f;
                a88Var.h(0.0f);
                a88Var.setAlpha(0.0f);
                a88Var.j();
                break;
            case 6:
                AnimatorSet animatorSet = (AnimatorSet) obj;
                if (animatorSet != null) {
                    animatorSet.start();
                    break;
                }
                break;
            case 7:
                v78 v78Var2 = (v78) ((fh0) obj).c;
                AnimatorSet animatorSet2 = (AnimatorSet) v78Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    v78Var2.e = null;
                    break;
                }
                break;
            case 8:
                uc8 uc8Var = (uc8) obj;
                ti1 ti1Var = uc8Var.b0;
                if (ti1Var != null) {
                    if (ti1Var.getParent() != null) {
                        ((ViewGroup) uc8Var.b0.getParent()).removeView(uc8Var.b0);
                    }
                    uc8Var.b0 = null;
                }
                uc8Var.d0 = null;
                super.onAnimationEnd(animator);
                break;
            case 9:
                vd8 vd8Var = (vd8) obj;
                bf8 bf8Var = vd8Var.E9;
                bf8Var.invalidate();
                vd8Var.setAnimatedTop(0);
                bf8Var.z2 = true;
                View view = vd8Var.y2;
                if (view != null && view.getVisibility() == 0) {
                    vd8Var.y2.setTranslationY(((1.0f - vd8Var.getTopViewEnterProgress()) * vd8Var.y2.getLayoutParams().height) + vd8Var.L2);
                }
                bf8Var.I1 = null;
                break;
            case 10:
                TextView[] textViewArr = ((ye8) obj).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                break;
            case 11:
                lg8 lg8Var = (lg8) obj;
                if (animator.equals(lg8Var.n)) {
                    lg8Var.n = null;
                    break;
                }
                break;
            case 12:
                ug8 ug8Var = (ug8) ((bv6) obj).b;
                if (animator.equals(ug8Var.d)) {
                    ug8Var.d = null;
                    break;
                }
                break;
            case 13:
                nm.i3(((ug8) obj).e, 1000L);
                break;
            case 14:
                yh8 yh8Var = (yh8) obj;
                ai8 ai8Var = yh8Var.h0;
                ai8Var.r = null;
                boolean z = ai8Var.x;
                zh8[] zh8VarArr = ai8Var.n;
                if (z) {
                    zh8VarArr[1].setVisibility(8);
                } else {
                    zh8 zh8Var = zh8VarArr[0];
                    zh8VarArr[0] = zh8VarArr[1];
                    zh8VarArr[1] = zh8Var;
                    zh8Var.setVisibility(8);
                    ai8Var.e = ai8Var.n[0].e == ai8Var.h.getFirstTabId();
                    ai8Var.h.j(1.0f, ai8Var.n[0].e);
                }
                ai8Var.s = false;
                yh8Var.c0 = false;
                yh8Var.b0 = false;
                aVar = ((e) ai8Var).actionBar;
                aVar.setEnabled(true);
                ai8Var.h.setEnabled(true);
                break;
            case 15:
                PhotoViewer photoViewer = (PhotoViewer) ((e98) obj).c;
                if (photoViewer.E2 != null) {
                    hh8 hh8Var = new hh8(this, (byte) 7);
                    photoViewer.L2 = hh8Var;
                    nm.i3(hh8Var, 860L);
                    break;
                }
                break;
            case 16:
                q qVar = (q) obj;
                PhotoViewer photoViewer2 = qVar.b;
                y53 y53Var = photoViewer2.G1.b;
                y53Var.q();
                CropAreaView cropAreaView = y53Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.G1.b.N = true;
                photoViewer2.r6 = null;
                photoViewer2.w4 = qVar.a;
                photoViewer2.e0().P.b(photoViewer2.w4 != 0);
                n46 n46Var = photoViewer2.O1;
                if (n46Var != null) {
                    n46Var.b(photoViewer2.w4 != 3);
                }
                if (photoViewer2.w4 != 3) {
                    photoViewer2.b6 = 0.0f;
                }
                photoViewer2.q6 = -1;
                photoViewer2.g6 = 1.0f;
                photoViewer2.c6 = 1.0f;
                photoViewer2.e6 = 0.0f;
                photoViewer2.f6 = 0.0f;
                photoViewer2.J2(1.0f);
                photoViewer2.x2 = true;
                photoViewer2.i0.invalidate();
                break;
            case 17:
                r rVar = (r) obj;
                PhotoViewer photoViewer3 = rVar.b;
                photoViewer3.M1.m0.setVisibility(0);
                photoViewer3.r6 = null;
                photoViewer3.w4 = rVar.a;
                photoViewer3.e0().P.b(photoViewer3.w4 != 0);
                n46 n46Var2 = photoViewer3.O1;
                if (n46Var2 != null) {
                    n46Var2.b(photoViewer3.w4 != 3);
                }
                if (photoViewer3.w4 != 3) {
                    photoViewer3.b6 = 0.0f;
                }
                photoViewer3.q6 = -1;
                photoViewer3.g6 = 1.0f;
                photoViewer3.c6 = 1.0f;
                photoViewer3.e6 = 0.0f;
                photoViewer3.f6 = 0.0f;
                photoViewer3.J2(1.0f);
                photoViewer3.x2 = true;
                photoViewer3.i0.invalidate();
                break;
            case 18:
                ((PhotoViewer) ((sk8) obj).t0).B3[0].setTag(null);
                break;
            case 19:
                ((tk8) obj).d.X1.n0 = 1.0f;
                break;
            case 20:
                PhotoViewer photoViewer4 = ((tk8) obj).d;
                photoViewer4.X1.setVisibility(4);
                photoViewer4.X1.n0 = 1.0f;
                break;
            case 21:
                nm.h3(new hh8(this, (byte) 9));
                break;
            case 22:
                PhotoViewer photoViewer5 = ((ok8) obj).c;
                if (animator.equals(photoViewer5.e8)) {
                    photoViewer5.e8 = null;
                    break;
                }
                break;
            case 23:
                ml8 ml8Var = (ml8) obj;
                if (ml8Var.e == animator) {
                    ml8Var.c[1].setVisibility(8);
                    ml8Var.e = null;
                    break;
                }
                break;
            case 24:
                om8 om8Var = (om8) obj;
                if (om8Var.C != null) {
                    om8Var.C = null;
                    om8Var.c();
                    break;
                }
                break;
            case 25:
                break;
            case 26:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                Runnable runnable = popupNotificationActivity.c0;
                if (runnable != null) {
                    runnable.run();
                    popupNotificationActivity.c0 = null;
                    break;
                }
                break;
            case 27:
                tr8 tr8Var = (tr8) obj;
                tr8Var.f = false;
                tr8Var.J = null;
                break;
            case 28:
                ct8 ct8Var = (ct8) obj;
                ct8Var.x = ct8Var.w ? 1.0f : 0.0f;
                ct8Var.e();
                break;
            default:
                super.onAnimationEnd(animator);
                ((vu8) obj).x = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 16:
                PhotoViewer photoViewer = ((q) this.b).b;
                photoViewer.Y0.setVisibility(0);
                photoViewer.G1.setVisibility(0);
                break;
            case 17:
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
