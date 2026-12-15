// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        kz9 kz9Var;
        float f;
        g7a g7aVar;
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
                vf5 vf5Var = (vf5) obj2;
                vd5 vd5Var = vf5Var.o4;
                wg5 wg5Var = (wg5) obj;
                if (wg5Var != null) {
                    wg5Var.f = false;
                }
                sv7.f(vf5Var.j1.a).j(vf5Var.O4);
                vf5Var.N4 = false;
                boolean z = this.b;
                float f2 = z ? 1.0f : 0.0f;
                vf5Var.S3 = f2;
                vf5Var.P3.n = f2;
                if (z) {
                    vd5Var.setAlpha(1.0f);
                    vd5Var.setScaleX(1.0f);
                    vd5Var.setScaleY(1.0f);
                    vd5Var.setTranslationX(0.0f);
                    vd5Var.setTranslationY(0.0f);
                } else {
                    vf5Var.H4.setAlpha(0);
                    vf5Var.M0();
                    if (vf5Var.T3.getParent() != null) {
                        vf5Var.b.removeView(vf5Var.T3);
                    }
                    vf5Var.T3 = null;
                    vd5Var.setVisibility(8);
                    vf5Var.U3 = false;
                    vf5Var.N1.X = true;
                    vf5Var.Q3.setVisibility(8);
                    if (vf5Var.h2) {
                        vf5Var.h2 = false;
                        vf5Var.y0(true);
                    }
                    wg5 wg5Var2 = vf5Var.K4;
                    if (wg5Var2 != null) {
                        wg5Var2.a.setRoundCorners(0.0f);
                    }
                }
                vf5Var.D0();
                vf5Var.b.invalidate();
                vf5Var.h1.invalidate();
                vf5Var.F1.invalidate();
                break;
            case 5:
                wg5 wg5Var3 = (wg5) obj2;
                wg5 wg5Var4 = (wg5) obj;
                wg5Var4.setScaleX(1.0f);
                wg5Var4.setScaleY(1.0f);
                wg5Var4.setAlpha(1.0f);
                if (this.b) {
                    wg5Var3.y.removeView(wg5Var4);
                    wg5Var3.e();
                }
                wg5Var4.setVisibility(8);
                break;
            case 6:
                twa twaVar = (twa) obj;
                lo6 lo6Var = (lo6) obj2;
                if (!lo6Var.K && this.b) {
                    lo6Var.M1(true, true);
                }
                twaVar.setVisibility(8);
                twaVar.g();
                twaVar.setX(0.0f);
                break;
            case 7:
                er8 er8Var = (er8) obj2;
                er8Var.E = this.b ? 1.0f : 0.0f;
                er8Var.c.invalidate();
                er8Var.d.invalidate();
                er8Var.e();
                wq8 wq8Var = (wq8) obj;
                if (wq8Var != null) {
                    wq8Var.run();
                    break;
                }
                break;
            case 8:
                n89 n89Var = (n89) obj2;
                if (n89Var.U == animator) {
                    n89Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            case 9:
                w89 w89Var = (w89) obj2;
                w89Var.n0();
                w89Var.d.setReveal(this.b ? 1.0f : 0.0f);
                ((Runnable) obj).run();
                break;
            case 10:
                ((c0a) obj2).P.k0 = null;
                if (!this.b && (kz9Var = (kz9) obj) != null) {
                    kz9Var.run();
                    break;
                }
                break;
            case 11:
                k3a k3aVar = (k3a) obj2;
                f = this.b ? 1.0f : 0.0f;
                k3aVar.r = f;
                k3aVar.E.setScaleX(bm.U1(0.8f, 1.0f, f));
                k3aVar.E.setScaleY(bm.U1(0.8f, 1.0f, k3aVar.r));
                k3aVar.E.setAlpha(k3aVar.r);
                k3aVar.s.invalidate();
                k3aVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    bm.f3(runnable);
                    break;
                }
                break;
            case 12:
                h7a h7aVar = (h7a) obj2;
                h7aVar.s = this.b ? 1.0f : 0.0f;
                h7aVar.b.invalidate();
                h7aVar.c.invalidate();
                h7aVar.e();
                TextView textView = h7aVar.E;
                if (textView != null) {
                    textView.setAlpha(h7aVar.s);
                }
                if (h7aVar.T) {
                    h7aVar.O.invalidate();
                }
                if (!h7aVar.T && (g7aVar = h7aVar.O) != null && g7aVar.getSeekBarWaveform() != null) {
                    w7a seekBarWaveform = h7aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = h7aVar.s;
                    yd2 yd2Var2 = seekBarWaveform.n;
                    if (yd2Var2 != null) {
                        yd2Var2.invalidate();
                    }
                }
                c7a c7aVar = (c7a) obj;
                if (c7aVar != null) {
                    c7aVar.run();
                    break;
                }
                break;
            case 13:
                pib pibVar = (pib) obj2;
                u1 u1Var = pibVar.c;
                f = this.b ? 1.0f : 0.0f;
                pibVar.E = f;
                u1Var.setAlpha(f);
                u1Var.setScaleX(bm.U1(0.9f, 1.0f, pibVar.E));
                u1Var.setScaleY(bm.U1(0.9f, 1.0f, pibVar.E));
                pibVar.b.invalidate();
                jib jibVar = (jib) obj;
                if (jibVar != null) {
                    bm.f3(jibVar);
                    break;
                }
                break;
            case 14:
                ((xlb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    break;
                }
                break;
            default:
                u3c u3cVar = (u3c) obj2;
                u3cVar.y = this.b ? 1.0f : 0.0f;
                u3cVar.b.invalidate();
                u3cVar.c.invalidate();
                u3cVar.e();
                ic8 ic8Var = (ic8) obj;
                if (ic8Var != null) {
                    ic8Var.run();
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
