// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cx extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cx(Object obj, Object obj2, boolean z, byte b) {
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
        uv9 uv9Var;
        float f;
        t3a t3aVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ex exVar = (ex) obj2;
                exVar.y = this.b ? 1.0f : 0.0f;
                if (!exVar.n) {
                    exVar.A();
                }
                exVar.u();
                c1 c1Var = (c1) obj;
                if (c1Var != null) {
                    c1Var.run();
                }
                exVar.r();
                break;
            case 1:
                bw1 bw1Var = (bw1) obj2;
                if (!this.b) {
                    Bitmap bitmap = bw1Var.T8;
                    if (bitmap != null) {
                        bw1Var.U8 = null;
                        bw1Var.V8 = null;
                        bitmap.recycle();
                        bw1Var.T8 = null;
                    }
                    ld2 ld2Var = (ld2) obj;
                    if (ld2Var != null) {
                        ld2Var.invalidate();
                    }
                    bw1Var.Nb(null);
                    bw1Var.e9 = null;
                    bw1Var.m1.invalidate();
                    bw1Var.A0.invalidate();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                ((ua2) obj2).O.setVisibility(this.b ? 0 : 8);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).setTranslationY(0.0f);
                }
                break;
            case 3:
                super.onAnimationEnd(animator);
                d73 d73Var = (d73) obj2;
                d73Var.F.remove((ValueAnimator) obj);
                d73Var.a(this.b);
                break;
            case 4:
                dd5 dd5Var = (dd5) obj2;
                cb5 cb5Var = dd5Var.o4;
                ee5 ee5Var = (ee5) obj;
                if (ee5Var != null) {
                    ee5Var.f = false;
                }
                ds7.f(dd5Var.j1.a).j(dd5Var.O4);
                dd5Var.N4 = false;
                boolean z = this.b;
                float f2 = z ? 1.0f : 0.0f;
                dd5Var.S3 = f2;
                dd5Var.P3.n = f2;
                if (z) {
                    cb5Var.setAlpha(1.0f);
                    cb5Var.setScaleX(1.0f);
                    cb5Var.setScaleY(1.0f);
                    cb5Var.setTranslationX(0.0f);
                    cb5Var.setTranslationY(0.0f);
                } else {
                    dd5Var.H4.setAlpha(0);
                    dd5Var.M0();
                    if (dd5Var.T3.getParent() != null) {
                        dd5Var.b.removeView(dd5Var.T3);
                    }
                    dd5Var.T3 = null;
                    cb5Var.setVisibility(8);
                    dd5Var.U3 = false;
                    dd5Var.N1.X = true;
                    dd5Var.Q3.setVisibility(8);
                    if (dd5Var.h2) {
                        dd5Var.h2 = false;
                        dd5Var.y0(true);
                    }
                    ee5 ee5Var2 = dd5Var.K4;
                    if (ee5Var2 != null) {
                        ee5Var2.a.setRoundCorners(0.0f);
                    }
                }
                dd5Var.D0();
                dd5Var.b.invalidate();
                dd5Var.h1.invalidate();
                dd5Var.F1.invalidate();
                break;
            case 5:
                ee5 ee5Var3 = (ee5) obj2;
                ee5 ee5Var4 = (ee5) obj;
                ee5Var4.setScaleX(1.0f);
                ee5Var4.setScaleY(1.0f);
                ee5Var4.setAlpha(1.0f);
                if (this.b) {
                    ee5Var3.y.removeView(ee5Var4);
                    ee5Var3.e();
                }
                ee5Var4.setVisibility(8);
                break;
            case 6:
                usa usaVar = (usa) obj;
                rl6 rl6Var = (rl6) obj2;
                if (!rl6Var.K && this.b) {
                    rl6Var.K1(true, true);
                }
                usaVar.setVisibility(8);
                usaVar.g();
                usaVar.setX(0.0f);
                break;
            case 7:
                on8 on8Var = (on8) obj2;
                on8Var.E = this.b ? 1.0f : 0.0f;
                on8Var.c.invalidate();
                on8Var.d.invalidate();
                on8Var.e();
                gn8 gn8Var = (gn8) obj;
                if (gn8Var != null) {
                    gn8Var.run();
                    break;
                }
                break;
            case 8:
                t49 t49Var = (t49) obj2;
                if (t49Var.U == animator) {
                    t49Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            case 9:
                b59 b59Var = (b59) obj2;
                b59Var.m0();
                b59Var.d.setReveal(this.b ? 1.0f : 0.0f);
                ((Runnable) obj).run();
                break;
            case 10:
                ((mw9) obj2).P.k0 = null;
                if (!this.b && (uv9Var = (uv9) obj) != null) {
                    uv9Var.run();
                    break;
                }
                break;
            case 11:
                vz9 vz9Var = (vz9) obj2;
                f = this.b ? 1.0f : 0.0f;
                vz9Var.r = f;
                vz9Var.E.setScaleX(ol.S1(0.8f, 1.0f, f));
                vz9Var.E.setScaleY(ol.S1(0.8f, 1.0f, vz9Var.r));
                vz9Var.E.setAlpha(vz9Var.r);
                vz9Var.s.invalidate();
                vz9Var.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    ol.d3(runnable);
                    break;
                }
                break;
            case 12:
                u3a u3aVar = (u3a) obj2;
                u3aVar.s = this.b ? 1.0f : 0.0f;
                u3aVar.b.invalidate();
                u3aVar.c.invalidate();
                u3aVar.e();
                TextView textView = u3aVar.E;
                if (textView != null) {
                    textView.setAlpha(u3aVar.s);
                }
                if (u3aVar.T) {
                    u3aVar.O.invalidate();
                }
                if (!u3aVar.T && (t3aVar = u3aVar.O) != null && t3aVar.getSeekBarWaveform() != null) {
                    h4a seekBarWaveform = u3aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = u3aVar.s;
                    ld2 ld2Var2 = seekBarWaveform.n;
                    if (ld2Var2 != null) {
                        ld2Var2.invalidate();
                    }
                }
                p3a p3aVar = (p3a) obj;
                if (p3aVar != null) {
                    p3aVar.run();
                    break;
                }
                break;
            case 13:
                eeb eebVar = (eeb) obj2;
                u1 u1Var = eebVar.c;
                f = this.b ? 1.0f : 0.0f;
                eebVar.E = f;
                u1Var.setAlpha(f);
                u1Var.setScaleX(ol.S1(0.9f, 1.0f, eebVar.E));
                u1Var.setScaleY(ol.S1(0.9f, 1.0f, eebVar.E));
                eebVar.b.invalidate();
                ydb ydbVar = (ydb) obj;
                if (ydbVar != null) {
                    ol.d3(ydbVar);
                    break;
                }
                break;
            case 14:
                ((nhb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    break;
                }
                break;
            default:
                izb izbVar = (izb) obj2;
                izbVar.y = this.b ? 1.0f : 0.0f;
                izbVar.b.invalidate();
                izbVar.c.invalidate();
                izbVar.e();
                q88 q88Var = (q88) obj;
                if (q88Var != null) {
                    q88Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cx(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public /* synthetic */ cx(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
