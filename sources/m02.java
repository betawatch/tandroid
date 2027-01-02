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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m02 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ m02(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                View view = (View) this.c;
                view.setTranslationY(0.0f);
                if (view instanceof nb2) {
                    ((nb2) view).getTransitionParams().i = false;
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
        Object obj2 = this.c;
        Object obj3 = this.b;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                final tz tzVar = (tz) obj3;
                f12 f12Var = (f12) obj4;
                if (f12Var.C2 == animator) {
                    n02 n02Var = f12Var.m1;
                    t02 t02Var = f12Var.K1;
                    Float valueOf = Float.valueOf(1.0f);
                    n02Var.getClass();
                    n02Var.a(t02Var, valueOf);
                    f12Var.l2.b(0.0f);
                    final float M = pm.M(78.0f);
                    eoa eoaVar = new eoa(new jl4(M));
                    foa foaVar = new foa(0.0f);
                    eoaVar.m = foaVar;
                    foaVar.a(0.75f);
                    eoaVar.m.b(500.0f);
                    eoaVar.b(new gt3() { // from class: k02
                        @Override // gt3
                        public final void a(eoa eoaVar2, float f, float f2) {
                            tzVar.o = f / M;
                            ((f12) m02.this.e).d.invalidate();
                        }
                    });
                    final fs0 fs0Var = (fs0) obj2;
                    final t02 t02Var2 = (t02) obj;
                    eoaVar.a(new ft3() { // from class: l02
                        @Override // ft3
                        public final void a(eoa eoaVar2, boolean z, float f, float f2) {
                            f12 f12Var2 = (f12) m02.this.e;
                            if (f12Var2.C2 != eoaVar2) {
                                return;
                            }
                            tz tzVar2 = tzVar;
                            tzVar2.m = false;
                            tzVar2.o = 0.0f;
                            f12Var2.L1.setTranslationY(0.0f);
                            f12Var2.L1.u();
                            f12Var2.d.invalidate();
                            fs0Var.run();
                            t02Var2.setTranslationY(0.0f);
                            f12Var2.u1();
                        }
                    });
                    f12Var.C2 = eoaVar;
                    eoaVar.h();
                    break;
                }
                break;
            case 1:
                z89 z89Var = (z89) obj3;
                oa2 oa2Var = (oa2) obj4;
                View view = (View) obj2;
                if (view instanceof nb2) {
                    ((nb2) view).getTransitionParams().i = false;
                }
                ((ViewPropertyAnimator) obj).setListener(null);
                if (oa2Var.y.remove(z89Var)) {
                    oa2Var.u(z89Var);
                    oa2Var.G();
                    break;
                }
                break;
            case 2:
                ((z89) obj2).a.setAlpha(1.0f);
                ((AnimatorSet) obj).removeAllListeners();
                hi3 hi3Var = (hi3) obj4;
                gl3 gl3Var = (gl3) obj3;
                hi3Var.d(gl3Var.a);
                ArrayList arrayList = hi3Var.y;
                arrayList.remove(gl3Var.a);
                hi3Var.A();
                hi3Var.d(gl3Var.b);
                arrayList.remove(gl3Var.b);
                hi3Var.A();
                break;
            case 3:
                ((ViewPropertyAnimator) obj2).setListener(null);
                View view2 = (View) obj;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                ai4 ai4Var = (ai4) obj4;
                z89 z89Var2 = (z89) obj3;
                ai4Var.d(z89Var2);
                ai4Var.A.remove(z89Var2);
                ai4Var.G();
                break;
            case 4:
                Runnable runnable = (Runnable) obj;
                ProfileActivity profileActivity = (ProfileActivity) obj4;
                a aVar = (a) obj3;
                if (aVar != null) {
                    aVar.setSkipDrawChild(false);
                }
                t7 t7Var = (t7) obj2;
                if (t7Var != null) {
                    t7Var.setAlpha(1.0f);
                }
                if (profileActivity.fragmentView != null) {
                    profileActivity.i0.setProgressToExpand(0.0f);
                    profileActivity.a.setLayerType(0, null);
                    runnable.run();
                    if (profileActivity.M1 == 2) {
                        profileActivity.M1 = (byte) 1;
                        profileActivity.i0.setForegroundAlpha(1.0f);
                        profileActivity.b0.setVisibility(8);
                        profileActivity.r0.setAlpha(1.0f);
                        profileActivity.r0.L();
                        profileActivity.r0.setVisibility(0);
                    }
                    profileActivity.i5 = null;
                    profileActivity.j5 = 0.0f;
                    profileActivity.k5 = null;
                    profileActivity.c0.invalidate();
                    profileActivity.v5 = null;
                    profileActivity.u5 = null;
                    profileActivity.fragmentView.invalidate();
                    break;
                } else {
                    runnable.run();
                    break;
                }
            case 5:
                ((yga) obj4).x1 = false;
                View view3 = (View) obj3;
                if (view3.getParent() != null) {
                    ((ega) obj2).removeView(view3);
                    ((Bitmap) obj).recycle();
                    break;
                }
                break;
            default:
                cvf cvfVar = (cvf) obj4;
                TextView[] textViewArr = cvfVar.a;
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
                cvfVar.f = false;
                CharSequence charSequence = cvfVar.e;
                if (charSequence != null) {
                    if (charSequence.equals("timer")) {
                        cvfVar.e(true);
                    } else {
                        textViewArr[1].setText(cvfVar.e);
                        cvfVar.a(textViewArr[0], textViewArr[1], new fpf(this, (byte) 13));
                    }
                    cvfVar.e = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
            case 2:
            case 3:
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

    private final void c(Animator animator) {
    }
}
