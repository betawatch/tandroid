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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class g22 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ g22(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
                if (view instanceof yd2) {
                    ((yd2) view).getTransitionParams().i = false;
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
                final iz izVar = (iz) obj3;
                b32 b32Var = (b32) obj4;
                if (b32Var.z2 == animator) {
                    h22 h22Var = b32Var.j1;
                    p22 p22Var = b32Var.H1;
                    Float valueOf = Float.valueOf(1.0f);
                    h22Var.getClass();
                    h22Var.a(p22Var, valueOf);
                    b32Var.i2.b(0.0f);
                    final float M = bm.M(78.0f);
                    pza pzaVar = new pza(new vo4(M));
                    qza qzaVar = new qza(0.0f);
                    pzaVar.m = qzaVar;
                    qzaVar.a(0.75f);
                    pzaVar.m.b(500.0f);
                    pzaVar.b(new rv3() { // from class: e22
                        @Override // rv3
                        public final void a(pza pzaVar2, float f, float f2) {
                            izVar.o = f / M;
                            ((b32) g22.this.e).d.invalidate();
                        }
                    });
                    final es0 es0Var = (es0) obj2;
                    final p22 p22Var2 = (p22) obj;
                    pzaVar.a(new qv3() { // from class: f22
                        @Override // qv3
                        public final void a(pza pzaVar2, boolean z, float f, float f2) {
                            b32 b32Var2 = (b32) g22.this.e;
                            if (b32Var2.z2 != pzaVar2) {
                                return;
                            }
                            iz izVar2 = izVar;
                            izVar2.m = false;
                            izVar2.o = 0.0f;
                            b32Var2.I1.setTranslationY(0.0f);
                            b32Var2.I1.v();
                            b32Var2.d.invalidate();
                            es0Var.run();
                            p22Var2.setTranslationY(0.0f);
                            b32Var2.u1();
                        }
                    });
                    b32Var.z2 = pzaVar;
                    pzaVar.h();
                    break;
                }
                break;
            case 1:
                hh9 hh9Var = (hh9) obj3;
                cd2 cd2Var = (cd2) obj4;
                View view = (View) obj2;
                if (view instanceof yd2) {
                    ((yd2) view).getTransitionParams().i = false;
                }
                ((ViewPropertyAnimator) obj).setListener(null);
                if (cd2Var.y.remove(hh9Var)) {
                    cd2Var.u(hh9Var);
                    cd2Var.G();
                    break;
                }
                break;
            case 2:
                ((hh9) obj2).a.setAlpha(1.0f);
                ((AnimatorSet) obj).removeAllListeners();
                nk3 nk3Var = (nk3) obj4;
                rn3 rn3Var = (rn3) obj3;
                nk3Var.d(rn3Var.a);
                ArrayList arrayList = nk3Var.y;
                arrayList.remove(rn3Var.a);
                nk3Var.A();
                nk3Var.d(rn3Var.b);
                arrayList.remove(rn3Var.b);
                nk3Var.A();
                break;
            case 3:
                ((ViewPropertyAnimator) obj2).setListener(null);
                View view2 = (View) obj;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                ml4 ml4Var = (ml4) obj4;
                hh9 hh9Var2 = (hh9) obj3;
                ml4Var.d(hh9Var2);
                ml4Var.A.remove(hh9Var2);
                ml4Var.G();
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
            case 5:
                ((tsa) obj4).L1 = false;
                View view3 = (View) obj3;
                if (view3.getParent() != null) {
                    ((nra) obj2).removeView(view3);
                    ((Bitmap) obj).recycle();
                    break;
                }
                break;
            default:
                swc swcVar = (swc) obj4;
                TextView[] textViewArr = swcVar.a;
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
                swcVar.f = false;
                CharSequence charSequence = swcVar.e;
                if (charSequence != null) {
                    if (charSequence.equals("timer")) {
                        swcVar.e(true);
                    } else {
                        textViewArr[1].setText(swcVar.e);
                        swcVar.a(textViewArr[0], textViewArr[1], new tlc(this, (byte) 22));
                    }
                    swcVar.e = null;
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
