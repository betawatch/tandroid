// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ux extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ux(Object obj, Object obj2, boolean z, byte b) {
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
        pu9 pu9Var;
        float f;
        h2a h2aVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                wx wxVar = (wx) obj2;
                wxVar.y = this.b ? 1.0f : 0.0f;
                if (!wxVar.n) {
                    wxVar.A();
                }
                wxVar.u();
                b1 b1Var = (b1) obj;
                if (b1Var != null) {
                    b1Var.run();
                }
                wxVar.r();
                break;
            case 1:
                wu1 wu1Var = (wu1) obj2;
                if (!this.b) {
                    Bitmap bitmap = wu1Var.a9;
                    if (bitmap != null) {
                        wu1Var.b9 = null;
                        wu1Var.c9 = null;
                        bitmap.recycle();
                        wu1Var.a9 = null;
                    }
                    hc2 hc2Var = (hc2) obj;
                    if (hc2Var != null) {
                        hc2Var.invalidate();
                    }
                    wu1Var.ac(null);
                    wu1Var.l9 = null;
                    wu1Var.q1.invalidate();
                    wu1Var.E0.invalidate();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                ((u92) obj2).S.setVisibility(this.b ? 0 : 8);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).setTranslationY(0.0f);
                }
                break;
            case 3:
                super.onAnimationEnd(animator);
                n53 n53Var = (n53) obj2;
                n53Var.F.remove((ValueAnimator) obj);
                n53Var.a(this.b);
                break;
            case 4:
                rd5 rd5Var = (rd5) obj2;
                hc5 hc5Var = rd5Var.r4;
                qe5 qe5Var = (qe5) obj;
                if (qe5Var != null) {
                    qe5Var.f = false;
                }
                ws7.f(rd5Var.m1.a).j(rd5Var.R4);
                rd5Var.Q4 = false;
                boolean z = this.b;
                float f2 = z ? 1.0f : 0.0f;
                rd5Var.V3 = f2;
                rd5Var.S3.n = f2;
                if (z) {
                    hc5Var.setAlpha(1.0f);
                    hc5Var.setScaleX(1.0f);
                    hc5Var.setScaleY(1.0f);
                    hc5Var.setTranslationX(0.0f);
                    hc5Var.setTranslationY(0.0f);
                } else {
                    rd5Var.K4.setAlpha(0);
                    rd5Var.N0();
                    if (rd5Var.W3.getParent() != null) {
                        rd5Var.b.removeView(rd5Var.W3);
                    }
                    rd5Var.W3 = null;
                    hc5Var.setVisibility(8);
                    rd5Var.X3 = false;
                    rd5Var.Q1.X = true;
                    rd5Var.T3.setVisibility(8);
                    if (rd5Var.k2) {
                        rd5Var.k2 = false;
                        rd5Var.y0(true);
                    }
                    qe5 qe5Var2 = rd5Var.N4;
                    if (qe5Var2 != null) {
                        qe5Var2.a.setRoundCorners(0.0f);
                    }
                }
                rd5Var.D0();
                rd5Var.b.invalidate();
                rd5Var.k1.invalidate();
                rd5Var.I1.invalidate();
                break;
            case 5:
                qe5 qe5Var3 = (qe5) obj2;
                qe5 qe5Var4 = (qe5) obj;
                qe5Var4.setScaleX(1.0f);
                qe5Var4.setScaleY(1.0f);
                qe5Var4.setAlpha(1.0f);
                if (this.b) {
                    qe5Var3.y.removeView(qe5Var4);
                    qe5Var3.e();
                }
                qe5Var4.setVisibility(8);
                break;
            case 6:
                iqa iqaVar = (iqa) obj;
                tl6 tl6Var = (tl6) obj2;
                if (!tl6Var.N && this.b) {
                    tl6Var.b2(true, true);
                }
                iqaVar.setVisibility(8);
                iqaVar.g();
                iqaVar.setX(0.0f);
                break;
            case 7:
                sn8 sn8Var = (sn8) obj2;
                sn8Var.H = this.b ? 1.0f : 0.0f;
                sn8Var.c.invalidate();
                sn8Var.d.invalidate();
                sn8Var.e();
                kn8 kn8Var = (kn8) obj;
                if (kn8Var != null) {
                    kn8Var.run();
                    break;
                }
                break;
            case 8:
                l49 l49Var = (l49) obj2;
                if (l49Var.a0 == animator) {
                    l49Var.a0 = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            case 9:
                t49 t49Var = (t49) obj2;
                t49Var.t0();
                t49Var.d.setReveal(this.b ? 1.0f : 0.0f);
                ((Runnable) obj).run();
                break;
            case 10:
                ((dv9) obj2).S.n0 = null;
                if (!this.b && (pu9Var = (pu9) obj) != null) {
                    pu9Var.run();
                    break;
                }
                break;
            case 11:
                ny9 ny9Var = (ny9) obj2;
                f = this.b ? 1.0f : 0.0f;
                ny9Var.r = f;
                ny9Var.H.setScaleX(pm.V1(0.8f, 1.0f, f));
                ny9Var.H.setScaleY(pm.V1(0.8f, 1.0f, ny9Var.r));
                ny9Var.H.setAlpha(ny9Var.r);
                ny9Var.s.invalidate();
                ny9Var.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    pm.h3(runnable);
                    break;
                }
                break;
            case 12:
                i2a i2aVar = (i2a) obj2;
                i2aVar.s = this.b ? 1.0f : 0.0f;
                i2aVar.b.invalidate();
                i2aVar.c.invalidate();
                i2aVar.e();
                TextView textView = i2aVar.H;
                if (textView != null) {
                    textView.setAlpha(i2aVar.s);
                }
                if (i2aVar.W) {
                    i2aVar.R.invalidate();
                }
                if (!i2aVar.W && (h2aVar = i2aVar.R) != null && h2aVar.getSeekBarWaveform() != null) {
                    y2a seekBarWaveform = i2aVar.R.getSeekBarWaveform();
                    seekBarWaveform.L = i2aVar.s;
                    hc2 hc2Var2 = seekBarWaveform.n;
                    if (hc2Var2 != null) {
                        hc2Var2.invalidate();
                    }
                }
                c2a c2aVar = (c2a) obj;
                if (c2aVar != null) {
                    c2aVar.run();
                    break;
                }
                break;
            case 13:
                kbb kbbVar = (kbb) obj2;
                t1 t1Var = kbbVar.c;
                f = this.b ? 1.0f : 0.0f;
                kbbVar.H = f;
                t1Var.setAlpha(f);
                t1Var.setScaleX(pm.V1(0.9f, 1.0f, kbbVar.H));
                t1Var.setScaleY(pm.V1(0.9f, 1.0f, kbbVar.H));
                kbbVar.b.invalidate();
                ebb ebbVar = (ebb) obj;
                if (ebbVar != null) {
                    pm.h3(ebbVar);
                    break;
                }
                break;
            case 14:
                ((neb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    break;
                }
                break;
            default:
                l0f l0fVar = (l0f) obj2;
                l0fVar.y = this.b ? 1.0f : 0.0f;
                l0fVar.b.invalidate();
                l0fVar.c.invalidate();
                l0fVar.e();
                xw7 xw7Var = (xw7) obj;
                if (xw7Var != null) {
                    xw7Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ux(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public /* synthetic */ ux(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
