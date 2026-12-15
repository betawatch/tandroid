// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        jz9 jz9Var;
        float f;
        f7a f7aVar;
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
                uf5 uf5Var = (uf5) obj2;
                ud5 ud5Var = uf5Var.o4;
                vg5 vg5Var = (vg5) obj;
                if (vg5Var != null) {
                    vg5Var.f = false;
                }
                rv7.f(uf5Var.j1.a).j(uf5Var.O4);
                uf5Var.N4 = false;
                boolean z = this.b;
                float f2 = z ? 1.0f : 0.0f;
                uf5Var.S3 = f2;
                uf5Var.P3.n = f2;
                if (z) {
                    ud5Var.setAlpha(1.0f);
                    ud5Var.setScaleX(1.0f);
                    ud5Var.setScaleY(1.0f);
                    ud5Var.setTranslationX(0.0f);
                    ud5Var.setTranslationY(0.0f);
                } else {
                    uf5Var.H4.setAlpha(0);
                    uf5Var.M0();
                    if (uf5Var.T3.getParent() != null) {
                        uf5Var.b.removeView(uf5Var.T3);
                    }
                    uf5Var.T3 = null;
                    ud5Var.setVisibility(8);
                    uf5Var.U3 = false;
                    uf5Var.N1.X = true;
                    uf5Var.Q3.setVisibility(8);
                    if (uf5Var.h2) {
                        uf5Var.h2 = false;
                        uf5Var.y0(true);
                    }
                    vg5 vg5Var2 = uf5Var.K4;
                    if (vg5Var2 != null) {
                        vg5Var2.a.setRoundCorners(0.0f);
                    }
                }
                uf5Var.D0();
                uf5Var.b.invalidate();
                uf5Var.h1.invalidate();
                uf5Var.F1.invalidate();
                break;
            case 5:
                vg5 vg5Var3 = (vg5) obj2;
                vg5 vg5Var4 = (vg5) obj;
                vg5Var4.setScaleX(1.0f);
                vg5Var4.setScaleY(1.0f);
                vg5Var4.setAlpha(1.0f);
                if (this.b) {
                    vg5Var3.y.removeView(vg5Var4);
                    vg5Var3.e();
                }
                vg5Var4.setVisibility(8);
                break;
            case 6:
                swa swaVar = (swa) obj;
                ko6 ko6Var = (ko6) obj2;
                if (!ko6Var.K && this.b) {
                    ko6Var.M1(true, true);
                }
                swaVar.setVisibility(8);
                swaVar.g();
                swaVar.setX(0.0f);
                break;
            case 7:
                dr8 dr8Var = (dr8) obj2;
                dr8Var.E = this.b ? 1.0f : 0.0f;
                dr8Var.c.invalidate();
                dr8Var.d.invalidate();
                dr8Var.e();
                vq8 vq8Var = (vq8) obj;
                if (vq8Var != null) {
                    vq8Var.run();
                    break;
                }
                break;
            case 8:
                m89 m89Var = (m89) obj2;
                if (m89Var.U == animator) {
                    m89Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            case 9:
                v89 v89Var = (v89) obj2;
                v89Var.n0();
                v89Var.d.setReveal(this.b ? 1.0f : 0.0f);
                ((Runnable) obj).run();
                break;
            case 10:
                ((b0a) obj2).P.k0 = null;
                if (!this.b && (jz9Var = (jz9) obj) != null) {
                    jz9Var.run();
                    break;
                }
                break;
            case 11:
                j3a j3aVar = (j3a) obj2;
                f = this.b ? 1.0f : 0.0f;
                j3aVar.r = f;
                j3aVar.E.setScaleX(bm.U1(0.8f, 1.0f, f));
                j3aVar.E.setScaleY(bm.U1(0.8f, 1.0f, j3aVar.r));
                j3aVar.E.setAlpha(j3aVar.r);
                j3aVar.s.invalidate();
                j3aVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    bm.f3(runnable);
                    break;
                }
                break;
            case 12:
                g7a g7aVar = (g7a) obj2;
                g7aVar.s = this.b ? 1.0f : 0.0f;
                g7aVar.b.invalidate();
                g7aVar.c.invalidate();
                g7aVar.e();
                TextView textView = g7aVar.E;
                if (textView != null) {
                    textView.setAlpha(g7aVar.s);
                }
                if (g7aVar.T) {
                    g7aVar.O.invalidate();
                }
                if (!g7aVar.T && (f7aVar = g7aVar.O) != null && f7aVar.getSeekBarWaveform() != null) {
                    v7a seekBarWaveform = g7aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = g7aVar.s;
                    yd2 yd2Var2 = seekBarWaveform.n;
                    if (yd2Var2 != null) {
                        yd2Var2.invalidate();
                    }
                }
                b7a b7aVar = (b7a) obj;
                if (b7aVar != null) {
                    b7aVar.run();
                    break;
                }
                break;
            case 13:
                mib mibVar = (mib) obj2;
                u1 u1Var = mibVar.c;
                f = this.b ? 1.0f : 0.0f;
                mibVar.E = f;
                u1Var.setAlpha(f);
                u1Var.setScaleX(bm.U1(0.9f, 1.0f, mibVar.E));
                u1Var.setScaleY(bm.U1(0.9f, 1.0f, mibVar.E));
                mibVar.b.invalidate();
                gib gibVar = (gib) obj;
                if (gibVar != null) {
                    bm.f3(gibVar);
                    break;
                }
                break;
            case 14:
                ((ulb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    break;
                }
                break;
            default:
                s3c s3cVar = (s3c) obj2;
                s3cVar.y = this.b ? 1.0f : 0.0f;
                s3cVar.b.invalidate();
                s3cVar.c.invalidate();
                s3cVar.e();
                hc8 hc8Var = (hc8) obj;
                if (hc8Var != null) {
                    hc8Var.run();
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
