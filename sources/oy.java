// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oy extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oy(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 8:
                this.b = true;
                break;
            case 9:
            default:
                super.onAnimationCancel(animator);
                break;
            case 10:
                this.b = true;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        g7a g7aVar;
        float f;
        ifa ifaVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                qy qyVar = (qy) obj2;
                qyVar.y = this.b ? 1.0f : 0.0f;
                if (!qyVar.n) {
                    qyVar.A();
                }
                qyVar.u();
                b1 b1Var = (b1) obj;
                if (b1Var != null) {
                    b1Var.run();
                }
                qyVar.r();
                break;
            case 1:
                qx1 qx1Var = (qx1) obj2;
                if (!this.b) {
                    Bitmap bitmap = qx1Var.a9;
                    if (bitmap != null) {
                        qx1Var.b9 = null;
                        qx1Var.c9 = null;
                        bitmap.recycle();
                        qx1Var.a9 = null;
                    }
                    vf2 vf2Var = (vf2) obj;
                    if (vf2Var != null) {
                        vf2Var.invalidate();
                    }
                    qx1Var.ac(null);
                    qx1Var.l9 = null;
                    qx1Var.q1.invalidate();
                    qx1Var.E0.invalidate();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                ((bd2) obj2).S.setVisibility(this.b ? 0 : 8);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).setTranslationY(0.0f);
                }
                break;
            case 3:
                super.onAnimationEnd(animator);
                w93 w93Var = (w93) obj2;
                w93Var.F.remove((ValueAnimator) obj);
                w93Var.a(this.b);
                break;
            case 4:
                nl5 nl5Var = (nl5) obj2;
                mj5 mj5Var = nl5Var.r4;
                nm5 nm5Var = (nm5) obj;
                if (nm5Var != null) {
                    nm5Var.f = false;
                }
                q28.f(nl5Var.m1.a).j(nl5Var.R4);
                nl5Var.Q4 = false;
                boolean z = this.b;
                float f2 = z ? 1.0f : 0.0f;
                nl5Var.V3 = f2;
                nl5Var.S3.n = f2;
                if (z) {
                    mj5Var.setAlpha(1.0f);
                    mj5Var.setScaleX(1.0f);
                    mj5Var.setScaleY(1.0f);
                    mj5Var.setTranslationX(0.0f);
                    mj5Var.setTranslationY(0.0f);
                } else {
                    nl5Var.K4.setAlpha(0);
                    nl5Var.N0();
                    if (nl5Var.W3.getParent() != null) {
                        nl5Var.b.removeView(nl5Var.W3);
                    }
                    nl5Var.W3 = null;
                    mj5Var.setVisibility(8);
                    nl5Var.X3 = false;
                    nl5Var.Q1.X = true;
                    nl5Var.T3.setVisibility(8);
                    if (nl5Var.k2) {
                        nl5Var.k2 = false;
                        nl5Var.z0(true);
                    }
                    nm5 nm5Var2 = nl5Var.N4;
                    if (nm5Var2 != null) {
                        nm5Var2.a.setRoundCorners(0.0f);
                    }
                }
                nl5Var.E0();
                nl5Var.b.invalidate();
                nl5Var.k1.invalidate();
                nl5Var.I1.invalidate();
                break;
            case 5:
                nm5 nm5Var3 = (nm5) obj2;
                nm5 nm5Var4 = (nm5) obj;
                nm5Var4.setScaleX(1.0f);
                nm5Var4.setScaleY(1.0f);
                nm5Var4.setAlpha(1.0f);
                if (this.b) {
                    nm5Var3.y.removeView(nm5Var4);
                    nm5Var3.e();
                }
                nm5Var4.setVisibility(8);
                break;
            case 6:
                i5b i5bVar = (i5b) obj;
                vu6 vu6Var = (vu6) obj2;
                if (!vu6Var.N && this.b) {
                    vu6Var.b2(true, true);
                }
                i5bVar.setVisibility(8);
                i5bVar.f();
                i5bVar.setX(0.0f);
                break;
            case 7:
                fy8 fy8Var = (fy8) obj2;
                fy8Var.H = this.b ? 1.0f : 0.0f;
                fy8Var.c.invalidate();
                fy8Var.d.invalidate();
                fy8Var.e();
                xx8 xx8Var = (xx8) obj;
                if (xx8Var != null) {
                    xx8Var.run();
                    break;
                }
                break;
            case 8:
                yf9 yf9Var = (yf9) obj2;
                if (yf9Var.a0 == animator) {
                    yf9Var.a0 = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            case 9:
                ig9 ig9Var = (ig9) obj2;
                ig9Var.u0();
                ig9Var.d.setReveal(this.b ? 1.0f : 0.0f);
                ((Runnable) obj).run();
                break;
            case 10:
                ((y7a) obj2).S.n0 = null;
                if (!this.b && (g7aVar = (g7a) obj) != null) {
                    g7aVar.run();
                    break;
                }
                break;
            case 11:
                jba jbaVar = (jba) obj2;
                f = this.b ? 1.0f : 0.0f;
                jbaVar.r = f;
                jbaVar.H.setScaleX(an.V1(0.8f, 1.0f, f));
                jbaVar.H.setScaleY(an.V1(0.8f, 1.0f, jbaVar.r));
                jbaVar.H.setAlpha(jbaVar.r);
                jbaVar.s.invalidate();
                jbaVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    an.h3(runnable);
                    break;
                }
                break;
            case 12:
                jfa jfaVar = (jfa) obj2;
                jfaVar.s = this.b ? 1.0f : 0.0f;
                jfaVar.b.invalidate();
                jfaVar.c.invalidate();
                jfaVar.e();
                TextView textView = jfaVar.H;
                if (textView != null) {
                    textView.setAlpha(jfaVar.s);
                }
                if (jfaVar.W) {
                    jfaVar.R.invalidate();
                }
                if (!jfaVar.W && (ifaVar = jfaVar.R) != null && ifaVar.getSeekBarWaveform() != null) {
                    zfa seekBarWaveform = jfaVar.R.getSeekBarWaveform();
                    seekBarWaveform.L = jfaVar.s;
                    vf2 vf2Var2 = seekBarWaveform.n;
                    if (vf2Var2 != null) {
                        vf2Var2.invalidate();
                    }
                }
                dfa dfaVar = (dfa) obj;
                if (dfaVar != null) {
                    dfaVar.run();
                    break;
                }
                break;
            case 13:
                frb frbVar = (frb) obj2;
                t1 t1Var = frbVar.c;
                f = this.b ? 1.0f : 0.0f;
                frbVar.H = f;
                t1Var.setAlpha(f);
                t1Var.setScaleX(an.V1(0.9f, 1.0f, frbVar.H));
                t1Var.setScaleY(an.V1(0.9f, 1.0f, frbVar.H));
                frbVar.b.invalidate();
                yqb yqbVar = (yqb) obj;
                if (yqbVar != null) {
                    an.h3(yqbVar);
                    break;
                }
                break;
            case 14:
                ((nub) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    break;
                }
                break;
            default:
                bwd bwdVar = (bwd) obj2;
                bwdVar.y = this.b ? 1.0f : 0.0f;
                bwdVar.b.invalidate();
                bwdVar.c.invalidate();
                bwdVar.e();
                hj8 hj8Var = (hj8) obj;
                if (hj8Var != null) {
                    hj8Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ oy(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public /* synthetic */ oy(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
