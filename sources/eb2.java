// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class eb2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public eb2(pi4 pi4Var, ub9 ub9Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.a = (byte) 2;
        this.e = pi4Var;
        this.b = ub9Var;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                View view = (View) this.c;
                view.setTranslationY(0.0f);
                if (view instanceof fc2) {
                    ((fc2) view).getTransitionParams().i = false;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.b;
        Object obj3 = this.c;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                ub9 ub9Var = (ub9) obj2;
                jb2 jb2Var = (jb2) obj4;
                View view = (View) obj3;
                if (view instanceof fc2) {
                    ((fc2) view).getTransitionParams().i = false;
                }
                ((ViewPropertyAnimator) obj).setListener(null);
                if (jb2Var.y.remove(ub9Var)) {
                    jb2Var.u(ub9Var);
                    jb2Var.G();
                    break;
                }
                break;
            case 1:
                ((ub9) obj2).a.setAlpha(1.0f);
                ((AnimatorSet) obj).removeAllListeners();
                ei3 ei3Var = (ei3) obj4;
                kl3 kl3Var = (kl3) obj3;
                ei3Var.d(kl3Var.a);
                ArrayList arrayList = ei3Var.y;
                arrayList.remove(kl3Var.a);
                ei3Var.A();
                ei3Var.d(kl3Var.b);
                arrayList.remove(kl3Var.b);
                ei3Var.A();
                break;
            case 2:
                ((ViewPropertyAnimator) obj).setListener(null);
                View view2 = (View) obj3;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                pi4 pi4Var = (pi4) obj4;
                ub9 ub9Var2 = (ub9) obj2;
                pi4Var.d(ub9Var2);
                pi4Var.A.remove(ub9Var2);
                pi4Var.G();
                break;
            case 3:
                Runnable runnable = (Runnable) obj;
                ProfileActivity profileActivity = (ProfileActivity) obj4;
                a aVar = (a) obj2;
                if (aVar != null) {
                    aVar.setSkipDrawChild(false);
                }
                r7 r7Var = (r7) obj3;
                if (r7Var != null) {
                    r7Var.setAlpha(1.0f);
                }
                if (profileActivity.fragmentView != null) {
                    profileActivity.f0.setProgressToExpand(0.0f);
                    profileActivity.a.setLayerType(0, null);
                    runnable.run();
                    if (profileActivity.J1 == 2) {
                        profileActivity.J1 = (byte) 1;
                        profileActivity.f0.setForegroundAlpha(1.0f);
                        profileActivity.Y.setVisibility(8);
                        profileActivity.o0.setAlpha(1.0f);
                        profileActivity.o0.L();
                        profileActivity.o0.setVisibility(0);
                    }
                    profileActivity.a5 = null;
                    profileActivity.b5 = 0.0f;
                    profileActivity.Z.invalidate();
                    profileActivity.m5 = null;
                    profileActivity.l5 = null;
                    profileActivity.fragmentView.invalidate();
                    break;
                } else {
                    runnable.run();
                    break;
                }
            case 4:
                ((yma) obj4).L1 = false;
                View view3 = (View) obj3;
                if (view3.getParent() != null) {
                    ((tla) obj2).removeView(view3);
                    ((Bitmap) obj).recycle();
                    break;
                }
                break;
            default:
                hqc hqcVar = (hqc) obj4;
                TextView[] textViewArr = hqcVar.a;
                View view4 = (View) obj3;
                view4.setVisibility(8);
                view4.setAlpha(1.0f);
                view4.setTranslationY(0.0f);
                view4.setScaleY(1.0f);
                view4.setScaleX(1.0f);
                View view5 = (View) obj2;
                view5.setAlpha(1.0f);
                view5.setTranslationY(0.0f);
                view5.setVisibility(0);
                view5.setScaleY(1.0f);
                view5.setScaleX(1.0f);
                Runnable runnable2 = (Runnable) obj;
                if (runnable2 != null) {
                    runnable2.run();
                }
                hqcVar.f = false;
                CharSequence charSequence = hqcVar.e;
                if (charSequence != null) {
                    if (charSequence.equals("timer")) {
                        hqcVar.e(true);
                    } else {
                        textViewArr[1].setText(hqcVar.e);
                        hqcVar.a(textViewArr[0], textViewArr[1], new zoc(this, (byte) 6));
                    }
                    hqcVar.e = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ eb2(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.e = obj;
        this.c = obj2;
        this.b = obj3;
        this.d = obj4;
    }

    public /* synthetic */ eb2(Object obj, Object obj2, View view, Object obj3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = view;
        this.d = obj3;
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }

    private final void c(Animator animator) {
    }
}
