// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        ky9 ky9Var;
        float f;
        g6a g6aVar;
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
                pxVar.t();
                c1 c1Var = (c1) obj;
                if (c1Var != null) {
                    c1Var.run();
                }
                pxVar.r();
                break;
            case 1:
                kw1 kw1Var = (kw1) obj2;
                if (!this.b) {
                    Bitmap bitmap = kw1Var.T8;
                    if (bitmap != null) {
                        kw1Var.U8 = null;
                        kw1Var.V8 = null;
                        bitmap.recycle();
                        kw1Var.T8 = null;
                    }
                    vd2 vd2Var = (vd2) obj;
                    if (vd2Var != null) {
                        vd2Var.invalidate();
                    }
                    kw1Var.Ob(null);
                    kw1Var.e9 = null;
                    kw1Var.m1.invalidate();
                    kw1Var.A0.invalidate();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                ((eb2) obj2).O.setVisibility(this.b ? 0 : 8);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).setTranslationY(0.0f);
                }
                break;
            case 3:
                super.onAnimationEnd(animator);
                n73 n73Var = (n73) obj2;
                n73Var.F.remove((ValueAnimator) obj);
                n73Var.a(this.b);
                break;
            case 4:
                xe5 xe5Var = (xe5) obj2;
                xc5 xc5Var = xe5Var.o4;
                yf5 yf5Var = (yf5) obj;
                if (yf5Var != null) {
                    yf5Var.f = false;
                }
                dv7.f(xe5Var.j1.a).j(xe5Var.O4);
                xe5Var.N4 = false;
                boolean z = this.b;
                float f2 = z ? 1.0f : 0.0f;
                xe5Var.S3 = f2;
                xe5Var.P3.n = f2;
                if (z) {
                    xc5Var.setAlpha(1.0f);
                    xc5Var.setScaleX(1.0f);
                    xc5Var.setScaleY(1.0f);
                    xc5Var.setTranslationX(0.0f);
                    xc5Var.setTranslationY(0.0f);
                } else {
                    xe5Var.H4.setAlpha(0);
                    xe5Var.M0();
                    if (xe5Var.T3.getParent() != null) {
                        xe5Var.b.removeView(xe5Var.T3);
                    }
                    xe5Var.T3 = null;
                    xc5Var.setVisibility(8);
                    xe5Var.U3 = false;
                    xe5Var.N1.X = true;
                    xe5Var.Q3.setVisibility(8);
                    if (xe5Var.h2) {
                        xe5Var.h2 = false;
                        xe5Var.y0(true);
                    }
                    yf5 yf5Var2 = xe5Var.K4;
                    if (yf5Var2 != null) {
                        yf5Var2.a.setRoundCorners(0.0f);
                    }
                }
                xe5Var.D0();
                xe5Var.b.invalidate();
                xe5Var.h1.invalidate();
                xe5Var.F1.invalidate();
                break;
            case 5:
                yf5 yf5Var3 = (yf5) obj2;
                yf5 yf5Var4 = (yf5) obj;
                yf5Var4.setScaleX(1.0f);
                yf5Var4.setScaleY(1.0f);
                yf5Var4.setAlpha(1.0f);
                if (this.b) {
                    yf5Var3.y.removeView(yf5Var4);
                    yf5Var3.e();
                }
                yf5Var4.setVisibility(8);
                break;
            case 6:
                nva nvaVar = (nva) obj;
                nn6 nn6Var = (nn6) obj2;
                if (!nn6Var.K && this.b) {
                    nn6Var.L1(true, true);
                }
                nvaVar.setVisibility(8);
                nvaVar.g();
                nvaVar.setX(0.0f);
                break;
            case 7:
                kq8 kq8Var = (kq8) obj2;
                kq8Var.E = this.b ? 1.0f : 0.0f;
                kq8Var.c.invalidate();
                kq8Var.d.invalidate();
                kq8Var.e();
                cq8 cq8Var = (cq8) obj;
                if (cq8Var != null) {
                    cq8Var.run();
                    break;
                }
                break;
            case 8:
                s79 s79Var = (s79) obj2;
                if (s79Var.U == animator) {
                    s79Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            case 9:
                a89 a89Var = (a89) obj2;
                a89Var.m0();
                a89Var.d.setReveal(this.b ? 1.0f : 0.0f);
                ((Runnable) obj).run();
                break;
            case 10:
                ((cz9) obj2).P.k0 = null;
                if (!this.b && (ky9Var = (ky9) obj) != null) {
                    ky9Var.run();
                    break;
                }
                break;
            case 11:
                j2a j2aVar = (j2a) obj2;
                f = this.b ? 1.0f : 0.0f;
                j2aVar.r = f;
                j2aVar.E.setScaleX(bm.U1(0.8f, 1.0f, f));
                j2aVar.E.setScaleY(bm.U1(0.8f, 1.0f, j2aVar.r));
                j2aVar.E.setAlpha(j2aVar.r);
                j2aVar.s.invalidate();
                j2aVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    bm.f3(runnable);
                    break;
                }
                break;
            case 12:
                h6a h6aVar = (h6a) obj2;
                h6aVar.s = this.b ? 1.0f : 0.0f;
                h6aVar.b.invalidate();
                h6aVar.c.invalidate();
                h6aVar.e();
                TextView textView = h6aVar.E;
                if (textView != null) {
                    textView.setAlpha(h6aVar.s);
                }
                if (h6aVar.T) {
                    h6aVar.O.invalidate();
                }
                if (!h6aVar.T && (g6aVar = h6aVar.O) != null && g6aVar.getSeekBarWaveform() != null) {
                    u6a seekBarWaveform = h6aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = h6aVar.s;
                    vd2 vd2Var2 = seekBarWaveform.n;
                    if (vd2Var2 != null) {
                        vd2Var2.invalidate();
                    }
                }
                c6a c6aVar = (c6a) obj;
                if (c6aVar != null) {
                    c6aVar.run();
                    break;
                }
                break;
            case 13:
                xgb xgbVar = (xgb) obj2;
                u1 u1Var = xgbVar.c;
                f = this.b ? 1.0f : 0.0f;
                xgbVar.E = f;
                u1Var.setAlpha(f);
                u1Var.setScaleX(bm.U1(0.9f, 1.0f, xgbVar.E));
                u1Var.setScaleY(bm.U1(0.9f, 1.0f, xgbVar.E));
                xgbVar.b.invalidate();
                sgb sgbVar = (sgb) obj;
                if (sgbVar != null) {
                    bm.f3(sgbVar);
                    break;
                }
                break;
            case 14:
                ((gkb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    break;
                }
                break;
            default:
                z1c z1cVar = (z1c) obj2;
                z1cVar.y = this.b ? 1.0f : 0.0f;
                z1cVar.b.invalidate();
                z1cVar.c.invalidate();
                z1cVar.e();
                lb8 lb8Var = (lb8) obj;
                if (lb8Var != null) {
                    lb8Var.run();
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
