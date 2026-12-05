// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class e58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e58(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((PhotoViewer) ((v5) obj).c).B2 = null;
                break;
            case 19:
                ((jp8) obj).m1 = null;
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
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                if (animatorSet != null) {
                    animatorSet.start();
                    break;
                }
                break;
            case 1:
                i58 i58Var = (i58) ((eg0) this.b).c;
                AnimatorSet animatorSet2 = (AnimatorSet) i58Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    i58Var.e = null;
                    break;
                }
                break;
            case 2:
                pa8 pa8Var = (pa8) this.b;
                hi1 hi1Var = pa8Var.Y;
                if (hi1Var != null) {
                    if (hi1Var.getParent() != null) {
                        ((ViewGroup) pa8Var.Y.getParent()).removeView(pa8Var.Y);
                    }
                    pa8Var.Y = null;
                }
                pa8Var.a0 = null;
                super.onAnimationEnd(animator);
                break;
            case 3:
                pb8 pb8Var = (pb8) this.b;
                wc8 wc8Var = pb8Var.d8;
                wc8Var.invalidate();
                pb8Var.setAnimatedTop(0);
                wc8Var.P2 = true;
                View view = pb8Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    pb8Var.v2.setTranslationY(((1.0f - pb8Var.getTopViewEnterProgress()) * pb8Var.v2.getLayoutParams().height) + pb8Var.I2);
                }
                wc8Var.Y1 = null;
                break;
            case 4:
                TextView[] textViewArr = ((tc8) this.b).c;
                textViewArr[1].setVisibility(8);
                textViewArr[0].setAlpha(1.0f);
                textViewArr[0].setTranslationY(0.0f);
                break;
            case 5:
                le8 le8Var = (le8) this.b;
                if (animator.equals(le8Var.n)) {
                    le8Var.n = null;
                    break;
                }
                break;
            case 6:
                ve8 ve8Var = (ve8) ((k97) this.b).b;
                if (animator.equals(ve8Var.d)) {
                    ve8Var.d = null;
                    break;
                }
                break;
            case 7:
                pl.f3(((ve8) this.b).e, 1000L);
                break;
            case 8:
                yf8 yf8Var = (yf8) this.b;
                ag8 ag8Var = yf8Var.x0;
                ag8Var.r = null;
                boolean z = ag8Var.x;
                zf8[] zf8VarArr = ag8Var.n;
                if (z) {
                    zf8VarArr[1].setVisibility(8);
                } else {
                    zf8 zf8Var = zf8VarArr[0];
                    zf8VarArr[0] = zf8VarArr[1];
                    zf8VarArr[1] = zf8Var;
                    zf8Var.setVisibility(8);
                    ag8Var.e = ag8Var.n[0].e == ag8Var.h.getFirstTabId();
                    ag8Var.h.i(1.0f, ag8Var.n[0].e);
                }
                ag8Var.s = false;
                yf8Var.s0 = false;
                yf8Var.r0 = false;
                aVar = ((e) ag8Var).actionBar;
                aVar.setEnabled(true);
                ag8Var.h.setEnabled(true);
                break;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) ((v5) this.b).c;
                if (photoViewer.B2 != null) {
                    s58 s58Var = new s58(this, (byte) 22);
                    photoViewer.I2 = s58Var;
                    pl.f3(s58Var, 860L);
                    break;
                }
                break;
            case 10:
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
                x16 x16Var = photoViewer2.L1;
                if (x16Var != null) {
                    x16Var.b(photoViewer2.t4 != 3);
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
            case 11:
                u uVar = (u) this.b;
                PhotoViewer photoViewer3 = uVar.b;
                photoViewer3.J1.j0.setVisibility(0);
                photoViewer3.o6 = null;
                photoViewer3.t4 = uVar.a;
                photoViewer3.d0().M.b(photoViewer3.t4 != 0);
                x16 x16Var2 = photoViewer3.L1;
                if (x16Var2 != null) {
                    x16Var2.b(photoViewer3.t4 != 3);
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
            case 12:
                ((PhotoViewer) ((si8) this.b).q0).y3[0].setTag(null);
                break;
            case 13:
                ((ti8) this.b).d.U1.k0 = 1.0f;
                break;
            case 14:
                PhotoViewer photoViewer4 = ((ti8) this.b).d;
                photoViewer4.U1.setVisibility(4);
                photoViewer4.U1.k0 = 1.0f;
                break;
            case 15:
                pl.e3(new s58(this, (byte) 24));
                break;
            case 16:
                PhotoViewer photoViewer5 = ((oi8) this.b).c;
                if (animator.equals(photoViewer5.a8)) {
                    photoViewer5.a8 = null;
                    break;
                }
                break;
            case 17:
                nj8 nj8Var = (nj8) this.b;
                if (nj8Var.e == animator) {
                    nj8Var.c[1].setVisibility(8);
                    nj8Var.e = null;
                    break;
                }
                break;
            case 18:
                qk8 qk8Var = (qk8) this.b;
                if (qk8Var.C != null) {
                    qk8Var.C = null;
                    qk8Var.c();
                    break;
                }
                break;
            case 19:
                break;
            case 20:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
                Runnable runnable = popupNotificationActivity.Z;
                if (runnable != null) {
                    runnable.run();
                    popupNotificationActivity.Z = null;
                    break;
                }
                break;
            case 21:
                up8 up8Var = (up8) this.b;
                up8Var.f = false;
                up8Var.G = null;
                break;
            case 22:
                dr8 dr8Var = (dr8) this.b;
                dr8Var.s = dr8Var.r ? 1.0f : 0.0f;
                dr8Var.e();
                break;
            case 23:
                super.onAnimationEnd(animator);
                ((xs8) this.b).x = null;
                break;
            case 24:
                super.onAnimationEnd(animator);
                qu8 qu8Var = (qu8) this.b;
                if (qu8Var.getParent() != null) {
                    ((ViewGroup) qu8Var.getParent()).removeView(qu8Var);
                    break;
                }
                break;
            case 25:
                yrc yrcVar = (yrc) this.b;
                if (!yrcVar.a) {
                    yrcVar.W.w.T = true;
                    yrcVar.W.w.invalidate();
                    break;
                }
                break;
            case 26:
                ((cx8) this.b).b.V5 = null;
                break;
            case 27:
                ny8 ny8Var = (ny8) this.b;
                if (!ny8Var.F) {
                    ny8Var.setVisibility(8);
                    break;
                }
                break;
            case 28:
                r19 r19Var = (r19) this.b;
                if (animator.equals(r19Var.d)) {
                    r19Var.d = null;
                    break;
                }
                break;
            default:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) this.b;
                yw8 yw8Var = profileStoriesView.h;
                profileStoriesView.H = 1.0f;
                yw8Var.S = 1.0f;
                yw8Var.invalidate();
                profileStoriesView.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                PhotoViewer photoViewer = ((t) obj).b;
                photoViewer.V0.setVisibility(0);
                photoViewer.D1.setVisibility(0);
                break;
            case 11:
                break;
            case 27:
                ((ny8) obj).setVisibility(0);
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
