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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rr7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rr7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                ((PhotoViewer) ((t38) obj).c).E2 = null;
                break;
            case 25:
                ((el8) obj).p1 = null;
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
                sr7 sr7Var = (sr7) obj;
                sr7Var.f = 1.0f;
                sr7Var.invalidate();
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
                cz7 cz7Var = (cz7) obj;
                if (animator == cz7Var.r) {
                    cz7Var.f = cz7Var.h;
                    cz7Var.h = -1;
                    cz7Var.r = null;
                    break;
                }
                break;
            case 4:
                super.onAnimationEnd(animator);
                o08 o08Var = (o08) obj;
                ImageView imageView = o08Var.c;
                o08Var.c = o08Var.d;
                o08Var.d = imageView;
                imageView.bringToFront();
                o08Var.d.setVisibility(8);
                o08Var.h = null;
                break;
            case 5:
                q28 q28Var = (q28) obj;
                q28Var.W = null;
                q28Var.r.setText("");
                l28 l28Var = q28Var.s;
                int i = l28.n;
                l28Var.c(false);
                q28Var.setVisibility(8);
                q28Var.e0 = 0.0f;
                q28Var.h(0.0f);
                q28Var.setAlpha(0.0f);
                q28Var.j();
                break;
            case 6:
                AnimatorSet animatorSet = (AnimatorSet) obj;
                if (animatorSet != null) {
                    animatorSet.start();
                    break;
                }
                break;
            case 7:
                l28 l28Var2 = (l28) ((yg0) obj).c;
                AnimatorSet animatorSet2 = (AnimatorSet) l28Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    l28Var2.e = null;
                    break;
                }
                break;
            case 8:
                d78 d78Var = (d78) obj;
                yh1 yh1Var = d78Var.b0;
                if (yh1Var != null) {
                    if (yh1Var.getParent() != null) {
                        ((ViewGroup) d78Var.b0.getParent()).removeView(d78Var.b0);
                    }
                    d78Var.b0 = null;
                }
                d78Var.d0 = null;
                super.onAnimationEnd(animator);
                break;
            case 9:
                d88 d88Var = (d88) obj;
                f98 f98Var = d88Var.E9;
                f98Var.invalidate();
                d88Var.setAnimatedTop(0);
                f98Var.z2 = true;
                View view = d88Var.y2;
                if (view != null && view.getVisibility() == 0) {
                    d88Var.y2.setTranslationY(((1.0f - d88Var.getTopViewEnterProgress()) * d88Var.y2.getLayoutParams().height) + d88Var.L2);
                }
                f98Var.I1 = null;
                break;
            case 10:
                TextView[] textViewArr = ((c98) obj).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                break;
            case 11:
                qa8 qa8Var = (qa8) obj;
                if (animator.equals(qa8Var.n)) {
                    qa8Var.n = null;
                    break;
                }
                break;
            case 12:
                za8 za8Var = (za8) ((ci6) obj).b;
                if (animator.equals(za8Var.d)) {
                    za8Var.d = null;
                    break;
                }
                break;
            case 13:
                pm.i3(((za8) obj).e, 1000L);
                break;
            case 14:
                cc8 cc8Var = (cc8) obj;
                ec8 ec8Var = cc8Var.h0;
                ec8Var.r = null;
                boolean z = ec8Var.x;
                dc8[] dc8VarArr = ec8Var.n;
                if (z) {
                    dc8VarArr[1].setVisibility(8);
                } else {
                    dc8 dc8Var = dc8VarArr[0];
                    dc8VarArr[0] = dc8VarArr[1];
                    dc8VarArr[1] = dc8Var;
                    dc8Var.setVisibility(8);
                    ec8Var.e = ec8Var.n[0].e == ec8Var.h.getFirstTabId();
                    ec8Var.h.j(1.0f, ec8Var.n[0].e);
                }
                ec8Var.s = false;
                cc8Var.c0 = false;
                cc8Var.b0 = false;
                aVar = ((e) ec8Var).actionBar;
                aVar.setEnabled(true);
                ec8Var.h.setEnabled(true);
                break;
            case 15:
                PhotoViewer photoViewer = (PhotoViewer) ((t38) obj).c;
                if (photoViewer.E2 != null) {
                    rb8 rb8Var = new rb8(this, (byte) 5);
                    photoViewer.L2 = rb8Var;
                    pm.i3(rb8Var, 860L);
                    break;
                }
                break;
            case 16:
                q qVar = (q) obj;
                PhotoViewer photoViewer2 = qVar.b;
                h33 h33Var = photoViewer2.G1.b;
                h33Var.q();
                CropAreaView cropAreaView = h33Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.G1.b.N = true;
                photoViewer2.r6 = null;
                photoViewer2.w4 = qVar.a;
                photoViewer2.d0().P.b(photoViewer2.w4 != 0);
                bz5 bz5Var = photoViewer2.O1;
                if (bz5Var != null) {
                    bz5Var.b(photoViewer2.w4 != 3);
                }
                if (photoViewer2.w4 != 3) {
                    photoViewer2.b6 = 0.0f;
                }
                photoViewer2.q6 = -1;
                photoViewer2.g6 = 1.0f;
                photoViewer2.c6 = 1.0f;
                photoViewer2.e6 = 0.0f;
                photoViewer2.f6 = 0.0f;
                photoViewer2.K2(1.0f);
                photoViewer2.x2 = true;
                photoViewer2.i0.invalidate();
                break;
            case 17:
                r rVar = (r) obj;
                PhotoViewer photoViewer3 = rVar.b;
                photoViewer3.M1.m0.setVisibility(0);
                photoViewer3.r6 = null;
                photoViewer3.w4 = rVar.a;
                photoViewer3.d0().P.b(photoViewer3.w4 != 0);
                bz5 bz5Var2 = photoViewer3.O1;
                if (bz5Var2 != null) {
                    bz5Var2.b(photoViewer3.w4 != 3);
                }
                if (photoViewer3.w4 != 3) {
                    photoViewer3.b6 = 0.0f;
                }
                photoViewer3.q6 = -1;
                photoViewer3.g6 = 1.0f;
                photoViewer3.c6 = 1.0f;
                photoViewer3.e6 = 0.0f;
                photoViewer3.f6 = 0.0f;
                photoViewer3.K2(1.0f);
                photoViewer3.x2 = true;
                photoViewer3.i0.invalidate();
                break;
            case 18:
                ((PhotoViewer) ((ve8) obj).t0).B3[0].setTag(null);
                break;
            case 19:
                ((we8) obj).d.X1.n0 = 1.0f;
                break;
            case 20:
                PhotoViewer photoViewer4 = ((we8) obj).d;
                photoViewer4.X1.setVisibility(4);
                photoViewer4.X1.n0 = 1.0f;
                break;
            case 21:
                pm.h3(new rb8(this, (byte) 7));
                break;
            case 22:
                PhotoViewer photoViewer5 = ((re8) obj).c;
                if (animator.equals(photoViewer5.i8)) {
                    photoViewer5.i8 = null;
                    break;
                }
                break;
            case 23:
                pf8 pf8Var = (pf8) obj;
                if (pf8Var.e == animator) {
                    pf8Var.c[1].setVisibility(8);
                    pf8Var.e = null;
                    break;
                }
                break;
            case 24:
                sg8 sg8Var = (sg8) obj;
                if (sg8Var.C != null) {
                    sg8Var.C = null;
                    sg8Var.c();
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
                ol8 ol8Var = (ol8) obj;
                ol8Var.f = false;
                ol8Var.J = null;
                break;
            case 28:
                xm8 xm8Var = (xm8) obj;
                xm8Var.x = xm8Var.w ? 1.0f : 0.0f;
                xm8Var.e();
                break;
            default:
                super.onAnimationEnd(animator);
                ((mo8) obj).x = null;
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
