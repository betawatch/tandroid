// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nx extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nx(Object obj, Object obj2, boolean z, byte b) {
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
        gz9 gz9Var;
        float f;
        c7a c7aVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                px pxVar = (px) obj2;
                pxVar.y = this.b ? 1.0f : 0.0f;
                if (!pxVar.n) {
                    pxVar.A();
                }
                pxVar.u();
                c1 c1Var = (c1) obj;
                if (c1Var != null) {
                    c1Var.run();
                }
                pxVar.r();
                break;
            case 1:
                gw1 gw1Var = (gw1) obj2;
                if (!this.b) {
                    Bitmap bitmap = gw1Var.T8;
                    if (bitmap != null) {
                        gw1Var.U8 = null;
                        gw1Var.V8 = null;
                        bitmap.recycle();
                        gw1Var.T8 = null;
                    }
                    yd2 yd2Var = (yd2) obj;
                    if (yd2Var != null) {
                        yd2Var.invalidate();
                    }
                    gw1Var.Lb(null);
                    gw1Var.e9 = null;
                    gw1Var.m1.invalidate();
                    gw1Var.A0.invalidate();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                ((fb2) obj2).O.setVisibility(this.b ? 0 : 8);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).setTranslationY(0.0f);
                }
                break;
            case 3:
                super.onAnimationEnd(animator);
                z73 z73Var = (z73) obj2;
                z73Var.F.remove((ValueAnimator) obj);
                z73Var.a(this.b);
                break;
            case 4:
                sf5 sf5Var = (sf5) obj2;
                sd5 sd5Var = sf5Var.o4;
                tg5 tg5Var = (tg5) obj;
                if (tg5Var != null) {
                    tg5Var.f = false;
                }
                ov7.f(sf5Var.j1.a).j(sf5Var.O4);
                sf5Var.N4 = false;
                boolean z = this.b;
                float f2 = z ? 1.0f : 0.0f;
                sf5Var.S3 = f2;
                sf5Var.P3.n = f2;
                if (z) {
                    sd5Var.setAlpha(1.0f);
                    sd5Var.setScaleX(1.0f);
                    sd5Var.setScaleY(1.0f);
                    sd5Var.setTranslationX(0.0f);
                    sd5Var.setTranslationY(0.0f);
                } else {
                    sf5Var.H4.setAlpha(0);
                    sf5Var.M0();
                    if (sf5Var.T3.getParent() != null) {
                        sf5Var.b.removeView(sf5Var.T3);
                    }
                    sf5Var.T3 = null;
                    sd5Var.setVisibility(8);
                    sf5Var.U3 = false;
                    sf5Var.N1.X = true;
                    sf5Var.Q3.setVisibility(8);
                    if (sf5Var.h2) {
                        sf5Var.h2 = false;
                        sf5Var.y0(true);
                    }
                    tg5 tg5Var2 = sf5Var.K4;
                    if (tg5Var2 != null) {
                        tg5Var2.a.setRoundCorners(0.0f);
                    }
                }
                sf5Var.D0();
                sf5Var.b.invalidate();
                sf5Var.h1.invalidate();
                sf5Var.F1.invalidate();
                break;
            case 5:
                tg5 tg5Var3 = (tg5) obj2;
                tg5 tg5Var4 = (tg5) obj;
                tg5Var4.setScaleX(1.0f);
                tg5Var4.setScaleY(1.0f);
                tg5Var4.setAlpha(1.0f);
                if (this.b) {
                    tg5Var3.y.removeView(tg5Var4);
                    tg5Var3.e();
                }
                tg5Var4.setVisibility(8);
                break;
            case 6:
                pwa pwaVar = (pwa) obj;
                io6 io6Var = (io6) obj2;
                if (!io6Var.K && this.b) {
                    io6Var.M1(true, true);
                }
                pwaVar.setVisibility(8);
                pwaVar.g();
                pwaVar.setX(0.0f);
                break;
            case 7:
                ar8 ar8Var = (ar8) obj2;
                ar8Var.E = this.b ? 1.0f : 0.0f;
                ar8Var.c.invalidate();
                ar8Var.d.invalidate();
                ar8Var.e();
                sq8 sq8Var = (sq8) obj;
                if (sq8Var != null) {
                    sq8Var.run();
                    break;
                }
                break;
            case 8:
                j89 j89Var = (j89) obj2;
                if (j89Var.U == animator) {
                    j89Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            case 9:
                s89 s89Var = (s89) obj2;
                s89Var.n0();
                s89Var.d.setReveal(this.b ? 1.0f : 0.0f);
                ((Runnable) obj).run();
                break;
            case 10:
                ((yz9) obj2).P.k0 = null;
                if (!this.b && (gz9Var = (gz9) obj) != null) {
                    gz9Var.run();
                    break;
                }
                break;
            case 11:
                g3a g3aVar = (g3a) obj2;
                f = this.b ? 1.0f : 0.0f;
                g3aVar.r = f;
                g3aVar.E.setScaleX(bm.U1(0.8f, 1.0f, f));
                g3aVar.E.setScaleY(bm.U1(0.8f, 1.0f, g3aVar.r));
                g3aVar.E.setAlpha(g3aVar.r);
                g3aVar.s.invalidate();
                g3aVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    bm.f3(runnable);
                    break;
                }
                break;
            case 12:
                d7a d7aVar = (d7a) obj2;
                d7aVar.s = this.b ? 1.0f : 0.0f;
                d7aVar.b.invalidate();
                d7aVar.c.invalidate();
                d7aVar.e();
                TextView textView = d7aVar.E;
                if (textView != null) {
                    textView.setAlpha(d7aVar.s);
                }
                if (d7aVar.T) {
                    d7aVar.O.invalidate();
                }
                if (!d7aVar.T && (c7aVar = d7aVar.O) != null && c7aVar.getSeekBarWaveform() != null) {
                    s7a seekBarWaveform = d7aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = d7aVar.s;
                    yd2 yd2Var2 = seekBarWaveform.n;
                    if (yd2Var2 != null) {
                        yd2Var2.invalidate();
                    }
                }
                y6a y6aVar = (y6a) obj;
                if (y6aVar != null) {
                    y6aVar.run();
                    break;
                }
                break;
            case 13:
                fib fibVar = (fib) obj2;
                u1 u1Var = fibVar.c;
                f = this.b ? 1.0f : 0.0f;
                fibVar.E = f;
                u1Var.setAlpha(f);
                u1Var.setScaleX(bm.U1(0.9f, 1.0f, fibVar.E));
                u1Var.setScaleY(bm.U1(0.9f, 1.0f, fibVar.E));
                fibVar.b.invalidate();
                zhb zhbVar = (zhb) obj;
                if (zhbVar != null) {
                    bm.f3(zhbVar);
                    break;
                }
                break;
            case 14:
                ((nlb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    break;
                }
                break;
            default:
                l3c l3cVar = (l3c) obj2;
                l3cVar.y = this.b ? 1.0f : 0.0f;
                l3cVar.b.invalidate();
                l3cVar.c.invalidate();
                l3cVar.e();
                ec8 ec8Var = (ec8) obj;
                if (ec8Var != null) {
                    ec8Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ nx(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public /* synthetic */ nx(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
