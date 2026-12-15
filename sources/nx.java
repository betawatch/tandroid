// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        mz9 mz9Var;
        float f;
        i7a i7aVar;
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
                xf5 xf5Var = (xf5) obj2;
                xd5 xd5Var = xf5Var.o4;
                yg5 yg5Var = (yg5) obj;
                if (yg5Var != null) {
                    yg5Var.f = false;
                }
                uv7.f(xf5Var.j1.a).j(xf5Var.O4);
                xf5Var.N4 = false;
                boolean z = this.b;
                float f2 = z ? 1.0f : 0.0f;
                xf5Var.S3 = f2;
                xf5Var.P3.n = f2;
                if (z) {
                    xd5Var.setAlpha(1.0f);
                    xd5Var.setScaleX(1.0f);
                    xd5Var.setScaleY(1.0f);
                    xd5Var.setTranslationX(0.0f);
                    xd5Var.setTranslationY(0.0f);
                } else {
                    xf5Var.H4.setAlpha(0);
                    xf5Var.M0();
                    if (xf5Var.T3.getParent() != null) {
                        xf5Var.b.removeView(xf5Var.T3);
                    }
                    xf5Var.T3 = null;
                    xd5Var.setVisibility(8);
                    xf5Var.U3 = false;
                    xf5Var.N1.X = true;
                    xf5Var.Q3.setVisibility(8);
                    if (xf5Var.h2) {
                        xf5Var.h2 = false;
                        xf5Var.y0(true);
                    }
                    yg5 yg5Var2 = xf5Var.K4;
                    if (yg5Var2 != null) {
                        yg5Var2.a.setRoundCorners(0.0f);
                    }
                }
                xf5Var.D0();
                xf5Var.b.invalidate();
                xf5Var.h1.invalidate();
                xf5Var.F1.invalidate();
                break;
            case 5:
                yg5 yg5Var3 = (yg5) obj2;
                yg5 yg5Var4 = (yg5) obj;
                yg5Var4.setScaleX(1.0f);
                yg5Var4.setScaleY(1.0f);
                yg5Var4.setAlpha(1.0f);
                if (this.b) {
                    yg5Var3.y.removeView(yg5Var4);
                    yg5Var3.e();
                }
                yg5Var4.setVisibility(8);
                break;
            case 6:
                vwa vwaVar = (vwa) obj;
                no6 no6Var = (no6) obj2;
                if (!no6Var.K && this.b) {
                    no6Var.M1(true, true);
                }
                vwaVar.setVisibility(8);
                vwaVar.g();
                vwaVar.setX(0.0f);
                break;
            case 7:
                gr8 gr8Var = (gr8) obj2;
                gr8Var.E = this.b ? 1.0f : 0.0f;
                gr8Var.c.invalidate();
                gr8Var.d.invalidate();
                gr8Var.e();
                yq8 yq8Var = (yq8) obj;
                if (yq8Var != null) {
                    yq8Var.run();
                    break;
                }
                break;
            case 8:
                p89 p89Var = (p89) obj2;
                if (p89Var.U == animator) {
                    p89Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            case 9:
                y89 y89Var = (y89) obj2;
                y89Var.n0();
                y89Var.d.setReveal(this.b ? 1.0f : 0.0f);
                ((Runnable) obj).run();
                break;
            case 10:
                ((e0a) obj2).P.k0 = null;
                if (!this.b && (mz9Var = (mz9) obj) != null) {
                    mz9Var.run();
                    break;
                }
                break;
            case 11:
                m3a m3aVar = (m3a) obj2;
                f = this.b ? 1.0f : 0.0f;
                m3aVar.r = f;
                m3aVar.E.setScaleX(bm.U1(0.8f, 1.0f, f));
                m3aVar.E.setScaleY(bm.U1(0.8f, 1.0f, m3aVar.r));
                m3aVar.E.setAlpha(m3aVar.r);
                m3aVar.s.invalidate();
                m3aVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    bm.f3(runnable);
                    break;
                }
                break;
            case 12:
                j7a j7aVar = (j7a) obj2;
                j7aVar.s = this.b ? 1.0f : 0.0f;
                j7aVar.b.invalidate();
                j7aVar.c.invalidate();
                j7aVar.e();
                TextView textView = j7aVar.E;
                if (textView != null) {
                    textView.setAlpha(j7aVar.s);
                }
                if (j7aVar.T) {
                    j7aVar.O.invalidate();
                }
                if (!j7aVar.T && (i7aVar = j7aVar.O) != null && i7aVar.getSeekBarWaveform() != null) {
                    y7a seekBarWaveform = j7aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = j7aVar.s;
                    yd2 yd2Var2 = seekBarWaveform.n;
                    if (yd2Var2 != null) {
                        yd2Var2.invalidate();
                    }
                }
                e7a e7aVar = (e7a) obj;
                if (e7aVar != null) {
                    e7aVar.run();
                    break;
                }
                break;
            case 13:
                rib ribVar = (rib) obj2;
                u1 u1Var = ribVar.c;
                f = this.b ? 1.0f : 0.0f;
                ribVar.E = f;
                u1Var.setAlpha(f);
                u1Var.setScaleX(bm.U1(0.9f, 1.0f, ribVar.E));
                u1Var.setScaleY(bm.U1(0.9f, 1.0f, ribVar.E));
                ribVar.b.invalidate();
                lib libVar = (lib) obj;
                if (libVar != null) {
                    bm.f3(libVar);
                    break;
                }
                break;
            case 14:
                ((zlb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    break;
                }
                break;
            default:
                w3c w3cVar = (w3c) obj2;
                w3cVar.y = this.b ? 1.0f : 0.0f;
                w3cVar.b.invalidate();
                w3cVar.c.invalidate();
                w3cVar.e();
                kc8 kc8Var = (kc8) obj;
                if (kc8Var != null) {
                    kc8Var.run();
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
