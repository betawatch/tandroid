// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class pw extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pw(Object obj, Object obj2, boolean z, byte b) {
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
        fv9 fv9Var;
        float f;
        e3a e3aVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                rw rwVar = (rw) obj2;
                rwVar.y = this.b ? 1.0f : 0.0f;
                if (!rwVar.n) {
                    rwVar.A();
                }
                rwVar.u();
                c1 c1Var = (c1) obj;
                if (c1Var != null) {
                    c1Var.run();
                }
                rwVar.r();
                break;
            case 1:
                ov1 ov1Var = (ov1) obj2;
                if (!this.b) {
                    Bitmap bitmap = ov1Var.T8;
                    if (bitmap != null) {
                        ov1Var.U8 = null;
                        ov1Var.V8 = null;
                        bitmap.recycle();
                        ov1Var.T8 = null;
                    }
                    yc2 yc2Var = (yc2) obj;
                    if (yc2Var != null) {
                        yc2Var.invalidate();
                    }
                    ov1Var.Nb(null);
                    ov1Var.e9 = null;
                    ov1Var.m1.invalidate();
                    ov1Var.A0.invalidate();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                ((ha2) obj2).O.setVisibility(this.b ? 0 : 8);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).setTranslationY(0.0f);
                }
                break;
            case 3:
                super.onAnimationEnd(animator);
                k63 k63Var = (k63) obj2;
                k63Var.F.remove((ValueAnimator) obj);
                k63Var.a(this.b);
                break;
            case 4:
                jc5 jc5Var = (jc5) obj2;
                ia5 ia5Var = jc5Var.o4;
                kd5 kd5Var = (kd5) obj;
                if (kd5Var != null) {
                    kd5Var.f = false;
                }
                or7.f(jc5Var.j1.a).j(jc5Var.O4);
                jc5Var.N4 = false;
                boolean z = this.b;
                float f2 = z ? 1.0f : 0.0f;
                jc5Var.S3 = f2;
                jc5Var.P3.n = f2;
                if (z) {
                    ia5Var.setAlpha(1.0f);
                    ia5Var.setScaleX(1.0f);
                    ia5Var.setScaleY(1.0f);
                    ia5Var.setTranslationX(0.0f);
                    ia5Var.setTranslationY(0.0f);
                } else {
                    jc5Var.H4.setAlpha(0);
                    jc5Var.M0();
                    if (jc5Var.T3.getParent() != null) {
                        jc5Var.b.removeView(jc5Var.T3);
                    }
                    jc5Var.T3 = null;
                    ia5Var.setVisibility(8);
                    jc5Var.U3 = false;
                    jc5Var.N1.X = true;
                    jc5Var.Q3.setVisibility(8);
                    if (jc5Var.h2) {
                        jc5Var.h2 = false;
                        jc5Var.y0(true);
                    }
                    kd5 kd5Var2 = jc5Var.K4;
                    if (kd5Var2 != null) {
                        kd5Var2.a.setRoundCorners(0.0f);
                    }
                }
                jc5Var.D0();
                jc5Var.b.invalidate();
                jc5Var.h1.invalidate();
                jc5Var.F1.invalidate();
                break;
            case 5:
                kd5 kd5Var3 = (kd5) obj2;
                kd5 kd5Var4 = (kd5) obj;
                kd5Var4.setScaleX(1.0f);
                kd5Var4.setScaleY(1.0f);
                kd5Var4.setAlpha(1.0f);
                if (this.b) {
                    kd5Var3.y.removeView(kd5Var4);
                    kd5Var3.e();
                }
                kd5Var4.setVisibility(8);
                break;
            case 6:
                csa csaVar = (csa) obj;
                xk6 xk6Var = (xk6) obj2;
                if (!xk6Var.K && this.b) {
                    xk6Var.K1(true, true);
                }
                csaVar.setVisibility(8);
                csaVar.g();
                csaVar.setX(0.0f);
                break;
            case 7:
                an8 an8Var = (an8) obj2;
                an8Var.E = this.b ? 1.0f : 0.0f;
                an8Var.c.invalidate();
                an8Var.d.invalidate();
                an8Var.e();
                rm8 rm8Var = (rm8) obj;
                if (rm8Var != null) {
                    rm8Var.run();
                    break;
                }
                break;
            case 8:
                d49 d49Var = (d49) obj2;
                if (d49Var.U == animator) {
                    d49Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            case 9:
                l49 l49Var = (l49) obj2;
                l49Var.m0();
                l49Var.d.setReveal(this.b ? 1.0f : 0.0f);
                ((Runnable) obj).run();
                break;
            case 10:
                ((xv9) obj2).P.k0 = null;
                if (!this.b && (fv9Var = (fv9) obj) != null) {
                    fv9Var.run();
                    break;
                }
                break;
            case 11:
                gz9 gz9Var = (gz9) obj2;
                f = this.b ? 1.0f : 0.0f;
                gz9Var.r = f;
                gz9Var.E.setScaleX(gl.S1(0.8f, 1.0f, f));
                gz9Var.E.setScaleY(gl.S1(0.8f, 1.0f, gz9Var.r));
                gz9Var.E.setAlpha(gz9Var.r);
                gz9Var.s.invalidate();
                gz9Var.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    gl.d3(runnable);
                    break;
                }
                break;
            case 12:
                f3a f3aVar = (f3a) obj2;
                f3aVar.s = this.b ? 1.0f : 0.0f;
                f3aVar.b.invalidate();
                f3aVar.c.invalidate();
                f3aVar.e();
                TextView textView = f3aVar.E;
                if (textView != null) {
                    textView.setAlpha(f3aVar.s);
                }
                if (f3aVar.T) {
                    f3aVar.O.invalidate();
                }
                if (!f3aVar.T && (e3aVar = f3aVar.O) != null && e3aVar.getSeekBarWaveform() != null) {
                    s3a seekBarWaveform = f3aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = f3aVar.s;
                    yc2 yc2Var2 = seekBarWaveform.n;
                    if (yc2Var2 != null) {
                        yc2Var2.invalidate();
                    }
                }
                a3a a3aVar = (a3a) obj;
                if (a3aVar != null) {
                    a3aVar.run();
                    break;
                }
                break;
            case 13:
                mdb mdbVar = (mdb) obj2;
                u1 u1Var = mdbVar.c;
                f = this.b ? 1.0f : 0.0f;
                mdbVar.E = f;
                u1Var.setAlpha(f);
                u1Var.setScaleX(gl.S1(0.9f, 1.0f, mdbVar.E));
                u1Var.setScaleY(gl.S1(0.9f, 1.0f, mdbVar.E));
                mdbVar.b.invalidate();
                gdb gdbVar = (gdb) obj;
                if (gdbVar != null) {
                    gl.d3(gdbVar);
                    break;
                }
                break;
            case 14:
                ((vgb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    break;
                }
                break;
            default:
                qyb qybVar = (qyb) obj2;
                qybVar.y = this.b ? 1.0f : 0.0f;
                qybVar.b.invalidate();
                qybVar.c.invalidate();
                qybVar.e();
                b88 b88Var = (b88) obj;
                if (b88Var != null) {
                    b88Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ pw(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public /* synthetic */ pw(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
