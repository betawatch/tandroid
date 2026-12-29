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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class my7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ my7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                ((PhotoViewer) ((wa8) obj).c).E2 = null;
                break;
            case 25:
                ((at8) obj).p1 = null;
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
                ny7 ny7Var = (ny7) obj;
                ny7Var.f = 1.0f;
                ny7Var.invalidate();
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
                c68 c68Var = (c68) obj;
                if (animator == c68Var.r) {
                    c68Var.f = c68Var.h;
                    c68Var.h = -1;
                    c68Var.r = null;
                    break;
                }
                break;
            case 4:
                super.onAnimationEnd(animator);
                o78 o78Var = (o78) obj;
                ImageView imageView = o78Var.c;
                o78Var.c = o78Var.d;
                o78Var.d = imageView;
                imageView.bringToFront();
                o78Var.d.setVisibility(8);
                o78Var.h = null;
                break;
            case 5:
                r98 r98Var = (r98) obj;
                r98Var.W = null;
                r98Var.r.setText("");
                m98 m98Var = r98Var.s;
                int i = m98.n;
                m98Var.b(false);
                r98Var.setVisibility(8);
                r98Var.e0 = 0.0f;
                r98Var.h(0.0f);
                r98Var.setAlpha(0.0f);
                r98Var.j();
                break;
            case 6:
                AnimatorSet animatorSet = (AnimatorSet) obj;
                if (animatorSet != null) {
                    animatorSet.start();
                    break;
                }
                break;
            case 7:
                m98 m98Var2 = (m98) ((fh0) obj).c;
                AnimatorSet animatorSet2 = (AnimatorSet) m98Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    m98Var2.e = null;
                    break;
                }
                break;
            case 8:
                ne8 ne8Var = (ne8) obj;
                ui1 ui1Var = ne8Var.b0;
                if (ui1Var != null) {
                    if (ui1Var.getParent() != null) {
                        ((ViewGroup) ne8Var.b0.getParent()).removeView(ne8Var.b0);
                    }
                    ne8Var.b0 = null;
                }
                ne8Var.d0 = null;
                super.onAnimationEnd(animator);
                break;
            case 9:
                nf8 nf8Var = (nf8) obj;
                tg8 tg8Var = nf8Var.E9;
                tg8Var.invalidate();
                nf8Var.setAnimatedTop(0);
                tg8Var.z2 = true;
                View view = nf8Var.y2;
                if (view != null && view.getVisibility() == 0) {
                    nf8Var.y2.setTranslationY(((1.0f - nf8Var.getTopViewEnterProgress()) * nf8Var.y2.getLayoutParams().height) + nf8Var.L2);
                }
                tg8Var.I1 = null;
                break;
            case 10:
                TextView[] textViewArr = ((qg8) obj).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                break;
            case 11:
                ei8 ei8Var = (ei8) obj;
                if (animator.equals(ei8Var.n)) {
                    ei8Var.n = null;
                    break;
                }
                break;
            case 12:
                ni8 ni8Var = (ni8) ((hw6) obj).b;
                if (animator.equals(ni8Var.d)) {
                    ni8Var.d = null;
                    break;
                }
                break;
            case 13:
                nm.i3(((ni8) obj).e, 1000L);
                break;
            case 14:
                qj8 qj8Var = (qj8) obj;
                sj8 sj8Var = qj8Var.h0;
                sj8Var.r = null;
                boolean z = sj8Var.x;
                rj8[] rj8VarArr = sj8Var.n;
                if (z) {
                    rj8VarArr[1].setVisibility(8);
                } else {
                    rj8 rj8Var = rj8VarArr[0];
                    rj8VarArr[0] = rj8VarArr[1];
                    rj8VarArr[1] = rj8Var;
                    rj8Var.setVisibility(8);
                    sj8Var.e = sj8Var.n[0].e == sj8Var.h.getFirstTabId();
                    sj8Var.h.j(1.0f, sj8Var.n[0].e);
                }
                sj8Var.s = false;
                qj8Var.c0 = false;
                qj8Var.b0 = false;
                aVar = ((e) sj8Var).actionBar;
                aVar.setEnabled(true);
                sj8Var.h.setEnabled(true);
                break;
            case 15:
                PhotoViewer photoViewer = (PhotoViewer) ((wa8) obj).c;
                if (photoViewer.E2 != null) {
                    zh8 zh8Var = new zh8(this, (byte) 9);
                    photoViewer.L2 = zh8Var;
                    nm.i3(zh8Var, 860L);
                    break;
                }
                break;
            case 16:
                q qVar = (q) obj;
                PhotoViewer photoViewer2 = qVar.b;
                z53 z53Var = photoViewer2.G1.b;
                z53Var.q();
                CropAreaView cropAreaView = z53Var.a;
                cropAreaView.setDimVisibility(true);
                cropAreaView.f(true, true);
                cropAreaView.invalidate();
                photoViewer2.G1.b.N = true;
                photoViewer2.r6 = null;
                photoViewer2.w4 = qVar.a;
                photoViewer2.d0().P.b(photoViewer2.w4 != 0);
                o46 o46Var = photoViewer2.O1;
                if (o46Var != null) {
                    o46Var.b(photoViewer2.w4 != 3);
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
                o46 o46Var2 = photoViewer3.O1;
                if (o46Var2 != null) {
                    o46Var2.b(photoViewer3.w4 != 3);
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
                ((PhotoViewer) ((km8) obj).t0).B3[0].setTag(null);
                break;
            case 19:
                ((lm8) obj).d.X1.n0 = 1.0f;
                break;
            case 20:
                PhotoViewer photoViewer4 = ((lm8) obj).d;
                photoViewer4.X1.setVisibility(4);
                photoViewer4.X1.n0 = 1.0f;
                break;
            case 21:
                nm.h3(new zh8(this, (byte) 11));
                break;
            case 22:
                PhotoViewer photoViewer5 = ((gm8) obj).c;
                if (animator.equals(photoViewer5.i8)) {
                    photoViewer5.i8 = null;
                    break;
                }
                break;
            case 23:
                en8 en8Var = (en8) obj;
                if (en8Var.e == animator) {
                    en8Var.c[1].setVisibility(8);
                    en8Var.e = null;
                    break;
                }
                break;
            case 24:
                go8 go8Var = (go8) obj;
                if (go8Var.C != null) {
                    go8Var.C = null;
                    go8Var.c();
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
                lt8 lt8Var = (lt8) obj;
                lt8Var.f = false;
                lt8Var.J = null;
                break;
            case 28:
                uu8 uu8Var = (uu8) obj;
                uu8Var.x = uu8Var.w ? 1.0f : 0.0f;
                uu8Var.e();
                break;
            default:
                super.onAnimationEnd(animator);
                ((ow8) obj).x = null;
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
