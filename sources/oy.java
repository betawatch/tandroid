// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
        f8a f8aVar;
        float f;
        hga hgaVar;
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
                rx1 rx1Var = (rx1) obj2;
                if (!this.b) {
                    Bitmap bitmap = rx1Var.a9;
                    if (bitmap != null) {
                        rx1Var.b9 = null;
                        rx1Var.c9 = null;
                        bitmap.recycle();
                        rx1Var.a9 = null;
                    }
                    wf2 wf2Var = (wf2) obj;
                    if (wf2Var != null) {
                        wf2Var.invalidate();
                    }
                    rx1Var.ac(null);
                    rx1Var.l9 = null;
                    rx1Var.q1.invalidate();
                    rx1Var.E0.invalidate();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                ((cd2) obj2).S.setVisibility(this.b ? 0 : 8);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).setTranslationY(0.0f);
                }
                break;
            case 3:
                super.onAnimationEnd(animator);
                x93 x93Var = (x93) obj2;
                x93Var.F.remove((ValueAnimator) obj);
                x93Var.a(this.b);
                break;
            case 4:
                pl5 pl5Var = (pl5) obj2;
                oj5 oj5Var = pl5Var.r4;
                pm5 pm5Var = (pm5) obj;
                if (pm5Var != null) {
                    pm5Var.f = false;
                }
                e38.f(pl5Var.m1.a).j(pl5Var.R4);
                pl5Var.Q4 = false;
                boolean z = this.b;
                float f2 = z ? 1.0f : 0.0f;
                pl5Var.V3 = f2;
                pl5Var.S3.n = f2;
                if (z) {
                    oj5Var.setAlpha(1.0f);
                    oj5Var.setScaleX(1.0f);
                    oj5Var.setScaleY(1.0f);
                    oj5Var.setTranslationX(0.0f);
                    oj5Var.setTranslationY(0.0f);
                } else {
                    pl5Var.K4.setAlpha(0);
                    pl5Var.N0();
                    if (pl5Var.W3.getParent() != null) {
                        pl5Var.b.removeView(pl5Var.W3);
                    }
                    pl5Var.W3 = null;
                    oj5Var.setVisibility(8);
                    pl5Var.X3 = false;
                    pl5Var.Q1.X = true;
                    pl5Var.T3.setVisibility(8);
                    if (pl5Var.k2) {
                        pl5Var.k2 = false;
                        pl5Var.z0(true);
                    }
                    pm5 pm5Var2 = pl5Var.N4;
                    if (pm5Var2 != null) {
                        pm5Var2.a.setRoundCorners(0.0f);
                    }
                }
                pl5Var.E0();
                pl5Var.b.invalidate();
                pl5Var.k1.invalidate();
                pl5Var.I1.invalidate();
                break;
            case 5:
                pm5 pm5Var3 = (pm5) obj2;
                pm5 pm5Var4 = (pm5) obj;
                pm5Var4.setScaleX(1.0f);
                pm5Var4.setScaleY(1.0f);
                pm5Var4.setAlpha(1.0f);
                if (this.b) {
                    pm5Var3.y.removeView(pm5Var4);
                    pm5Var3.e();
                }
                pm5Var4.setVisibility(8);
                break;
            case 6:
                h6b h6bVar = (h6b) obj;
                xu6 xu6Var = (xu6) obj2;
                if (!xu6Var.N && this.b) {
                    xu6Var.b2(true, true);
                }
                h6bVar.setVisibility(8);
                h6bVar.f();
                h6bVar.setX(0.0f);
                break;
            case 7:
                fz8 fz8Var = (fz8) obj2;
                fz8Var.H = this.b ? 1.0f : 0.0f;
                fz8Var.c.invalidate();
                fz8Var.d.invalidate();
                fz8Var.e();
                xy8 xy8Var = (xy8) obj;
                if (xy8Var != null) {
                    xy8Var.run();
                    break;
                }
                break;
            case 8:
                zg9 zg9Var = (zg9) obj2;
                if (zg9Var.a0 == animator) {
                    zg9Var.a0 = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            case 9:
                hh9 hh9Var = (hh9) obj2;
                hh9Var.u0();
                hh9Var.d.setReveal(this.b ? 1.0f : 0.0f);
                ((Runnable) obj).run();
                break;
            case 10:
                ((x8a) obj2).S.n0 = null;
                if (!this.b && (f8aVar = (f8a) obj) != null) {
                    f8aVar.run();
                    break;
                }
                break;
            case 11:
                ica icaVar = (ica) obj2;
                f = this.b ? 1.0f : 0.0f;
                icaVar.r = f;
                icaVar.H.setScaleX(an.V1(0.8f, 1.0f, f));
                icaVar.H.setScaleY(an.V1(0.8f, 1.0f, icaVar.r));
                icaVar.H.setAlpha(icaVar.r);
                icaVar.s.invalidate();
                icaVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    an.h3(runnable);
                    break;
                }
                break;
            case 12:
                iga igaVar = (iga) obj2;
                igaVar.s = this.b ? 1.0f : 0.0f;
                igaVar.b.invalidate();
                igaVar.c.invalidate();
                igaVar.e();
                TextView textView = igaVar.H;
                if (textView != null) {
                    textView.setAlpha(igaVar.s);
                }
                if (igaVar.W) {
                    igaVar.R.invalidate();
                }
                if (!igaVar.W && (hgaVar = igaVar.R) != null && hgaVar.getSeekBarWaveform() != null) {
                    yga seekBarWaveform = igaVar.R.getSeekBarWaveform();
                    seekBarWaveform.L = igaVar.s;
                    wf2 wf2Var2 = seekBarWaveform.n;
                    if (wf2Var2 != null) {
                        wf2Var2.invalidate();
                    }
                }
                cga cgaVar = (cga) obj;
                if (cgaVar != null) {
                    cgaVar.run();
                    break;
                }
                break;
            case 13:
                esb esbVar = (esb) obj2;
                t1 t1Var = esbVar.c;
                f = this.b ? 1.0f : 0.0f;
                esbVar.H = f;
                t1Var.setAlpha(f);
                t1Var.setScaleX(an.V1(0.9f, 1.0f, esbVar.H));
                t1Var.setScaleY(an.V1(0.9f, 1.0f, esbVar.H));
                esbVar.b.invalidate();
                xrb xrbVar = (xrb) obj;
                if (xrbVar != null) {
                    an.h3(xrbVar);
                    break;
                }
                break;
            case 14:
                ((lvb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    break;
                }
                break;
            default:
                nxd nxdVar = (nxd) obj2;
                nxdVar.y = this.b ? 1.0f : 0.0f;
                nxdVar.b.invalidate();
                nxdVar.c.invalidate();
                nxdVar.e();
                vc8 vc8Var = (vc8) obj;
                if (vc8Var != null) {
                    vc8Var.run();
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
