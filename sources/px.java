// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class px extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ px(Object obj, Object obj2, boolean z, byte b) {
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
        y6a y6aVar;
        float f;
        yea yeaVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                rx rxVar = (rx) obj2;
                rxVar.y = this.b ? 1.0f : 0.0f;
                if (!rxVar.n) {
                    rxVar.A();
                }
                rxVar.u();
                b1 b1Var = (b1) obj;
                if (b1Var != null) {
                    b1Var.run();
                }
                rxVar.r();
                break;
            case 1:
                zw1 zw1Var = (zw1) obj2;
                if (!this.b) {
                    Bitmap bitmap = zw1Var.X8;
                    if (bitmap != null) {
                        zw1Var.Y8 = null;
                        zw1Var.Z8 = null;
                        bitmap.recycle();
                        zw1Var.X8 = null;
                    }
                    bf2 bf2Var = (bf2) obj;
                    if (bf2Var != null) {
                        bf2Var.invalidate();
                    }
                    zw1Var.Tb(null);
                    zw1Var.i9 = null;
                    zw1Var.p1.invalidate();
                    zw1Var.D0.invalidate();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                ((ic2) obj2).R.setVisibility(this.b ? 0 : 8);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).setTranslationY(0.0f);
                }
                break;
            case 3:
                super.onAnimationEnd(animator);
                c93 c93Var = (c93) obj2;
                c93Var.F.remove((ValueAnimator) obj);
                c93Var.a(this.b);
                break;
            case 4:
                rk5 rk5Var = (rk5) obj2;
                qi5 qi5Var = rk5Var.r4;
                rl5 rl5Var = (rl5) obj;
                if (rl5Var != null) {
                    rl5Var.f = false;
                }
                v18.f(rk5Var.m1.a).j(rk5Var.R4);
                rk5Var.Q4 = false;
                boolean z = this.b;
                float f2 = z ? 1.0f : 0.0f;
                rk5Var.V3 = f2;
                rk5Var.S3.n = f2;
                if (z) {
                    qi5Var.setAlpha(1.0f);
                    qi5Var.setScaleX(1.0f);
                    qi5Var.setScaleY(1.0f);
                    qi5Var.setTranslationX(0.0f);
                    qi5Var.setTranslationY(0.0f);
                } else {
                    rk5Var.K4.setAlpha(0);
                    rk5Var.M0();
                    if (rk5Var.W3.getParent() != null) {
                        rk5Var.b.removeView(rk5Var.W3);
                    }
                    rk5Var.W3 = null;
                    qi5Var.setVisibility(8);
                    rk5Var.X3 = false;
                    rk5Var.Q1.X = true;
                    rk5Var.T3.setVisibility(8);
                    if (rk5Var.k2) {
                        rk5Var.k2 = false;
                        rk5Var.x0(true);
                    }
                    rl5 rl5Var2 = rk5Var.N4;
                    if (rl5Var2 != null) {
                        rl5Var2.a.setRoundCorners(0.0f);
                    }
                }
                rk5Var.D0();
                rk5Var.b.invalidate();
                rk5Var.k1.invalidate();
                rk5Var.I1.invalidate();
                break;
            case 5:
                rl5 rl5Var3 = (rl5) obj2;
                rl5 rl5Var4 = (rl5) obj;
                rl5Var4.setScaleX(1.0f);
                rl5Var4.setScaleY(1.0f);
                rl5Var4.setAlpha(1.0f);
                if (this.b) {
                    rl5Var3.y.removeView(rl5Var4);
                    rl5Var3.e();
                }
                rl5Var4.setVisibility(8);
                break;
            case 6:
                r4b r4bVar = (r4b) obj;
                ut6 ut6Var = (ut6) obj2;
                if (!ut6Var.N && this.b) {
                    ut6Var.T1(true, true);
                }
                r4bVar.setVisibility(8);
                r4bVar.g();
                r4bVar.setX(0.0f);
                break;
            case 7:
                xx8 xx8Var = (xx8) obj2;
                xx8Var.H = this.b ? 1.0f : 0.0f;
                xx8Var.c.invalidate();
                xx8Var.d.invalidate();
                xx8Var.e();
                px8 px8Var = (px8) obj;
                if (px8Var != null) {
                    px8Var.run();
                    break;
                }
                break;
            case 8:
                jf9 jf9Var = (jf9) obj2;
                if (jf9Var.a0 == animator) {
                    jf9Var.a0 = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            case 9:
                tf9 tf9Var = (tf9) obj2;
                tf9Var.t0();
                tf9Var.d.setReveal(this.b ? 1.0f : 0.0f);
                ((Runnable) obj).run();
                break;
            case 10:
                ((q7a) obj2).S.n0 = null;
                if (!this.b && (y6aVar = (y6a) obj) != null) {
                    y6aVar.run();
                    break;
                }
                break;
            case 11:
                cba cbaVar = (cba) obj2;
                f = this.b ? 1.0f : 0.0f;
                cbaVar.r = f;
                cbaVar.H.setScaleX(cm.U1(0.8f, 1.0f, f));
                cbaVar.H.setScaleY(cm.U1(0.8f, 1.0f, cbaVar.r));
                cbaVar.H.setAlpha(cbaVar.r);
                cbaVar.s.invalidate();
                cbaVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    cm.f3(runnable);
                    break;
                }
                break;
            case 12:
                zea zeaVar = (zea) obj2;
                zeaVar.s = this.b ? 1.0f : 0.0f;
                zeaVar.b.invalidate();
                zeaVar.c.invalidate();
                zeaVar.e();
                TextView textView = zeaVar.H;
                if (textView != null) {
                    textView.setAlpha(zeaVar.s);
                }
                if (zeaVar.W) {
                    zeaVar.R.invalidate();
                }
                if (!zeaVar.W && (yeaVar = zeaVar.R) != null && yeaVar.getSeekBarWaveform() != null) {
                    qfa seekBarWaveform = zeaVar.R.getSeekBarWaveform();
                    seekBarWaveform.L = zeaVar.s;
                    bf2 bf2Var2 = seekBarWaveform.n;
                    if (bf2Var2 != null) {
                        bf2Var2.invalidate();
                    }
                }
                uea ueaVar = (uea) obj;
                if (ueaVar != null) {
                    ueaVar.run();
                    break;
                }
                break;
            case 13:
                iqb iqbVar = (iqb) obj2;
                t1 t1Var = iqbVar.c;
                f = this.b ? 1.0f : 0.0f;
                iqbVar.H = f;
                t1Var.setAlpha(f);
                t1Var.setScaleX(cm.U1(0.9f, 1.0f, iqbVar.H));
                t1Var.setScaleY(cm.U1(0.9f, 1.0f, iqbVar.H));
                iqbVar.b.invalidate();
                dqb dqbVar = (dqb) obj;
                if (dqbVar != null) {
                    cm.f3(dqbVar);
                    break;
                }
                break;
            case 14:
                ((qtb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    break;
                }
                break;
            default:
                ecc eccVar = (ecc) obj2;
                eccVar.y = this.b ? 1.0f : 0.0f;
                eccVar.b.invalidate();
                eccVar.c.invalidate();
                eccVar.e();
                lb8 lb8Var = (lb8) obj;
                if (lb8Var != null) {
                    lb8Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ px(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public /* synthetic */ px(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
