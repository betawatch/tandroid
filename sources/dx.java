// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class dx extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dx(Object obj, Object obj2, boolean z, byte b) {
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
        vv9 vv9Var;
        float f;
        u3a u3aVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                fx fxVar = (fx) obj2;
                fxVar.y = this.b ? 1.0f : 0.0f;
                if (!fxVar.n) {
                    fxVar.A();
                }
                fxVar.u();
                c1 c1Var = (c1) obj;
                if (c1Var != null) {
                    c1Var.run();
                }
                fxVar.r();
                break;
            case 1:
                cw1 cw1Var = (cw1) obj2;
                if (!this.b) {
                    Bitmap bitmap = cw1Var.T8;
                    if (bitmap != null) {
                        cw1Var.U8 = null;
                        cw1Var.V8 = null;
                        bitmap.recycle();
                        cw1Var.T8 = null;
                    }
                    md2 md2Var = (md2) obj;
                    if (md2Var != null) {
                        md2Var.invalidate();
                    }
                    cw1Var.Nb(null);
                    cw1Var.e9 = null;
                    cw1Var.m1.invalidate();
                    cw1Var.A0.invalidate();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                ((va2) obj2).O.setVisibility(this.b ? 0 : 8);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).setTranslationY(0.0f);
                }
                break;
            case 3:
                super.onAnimationEnd(animator);
                e73 e73Var = (e73) obj2;
                e73Var.F.remove((ValueAnimator) obj);
                e73Var.a(this.b);
                break;
            case 4:
                fd5 fd5Var = (fd5) obj2;
                eb5 eb5Var = fd5Var.o4;
                ge5 ge5Var = (ge5) obj;
                if (ge5Var != null) {
                    ge5Var.f = false;
                }
                es7.f(fd5Var.j1.a).j(fd5Var.O4);
                fd5Var.N4 = false;
                boolean z = this.b;
                float f2 = z ? 1.0f : 0.0f;
                fd5Var.S3 = f2;
                fd5Var.P3.n = f2;
                if (z) {
                    eb5Var.setAlpha(1.0f);
                    eb5Var.setScaleX(1.0f);
                    eb5Var.setScaleY(1.0f);
                    eb5Var.setTranslationX(0.0f);
                    eb5Var.setTranslationY(0.0f);
                } else {
                    fd5Var.H4.setAlpha(0);
                    fd5Var.M0();
                    if (fd5Var.T3.getParent() != null) {
                        fd5Var.b.removeView(fd5Var.T3);
                    }
                    fd5Var.T3 = null;
                    eb5Var.setVisibility(8);
                    fd5Var.U3 = false;
                    fd5Var.N1.X = true;
                    fd5Var.Q3.setVisibility(8);
                    if (fd5Var.h2) {
                        fd5Var.h2 = false;
                        fd5Var.y0(true);
                    }
                    ge5 ge5Var2 = fd5Var.K4;
                    if (ge5Var2 != null) {
                        ge5Var2.a.setRoundCorners(0.0f);
                    }
                }
                fd5Var.D0();
                fd5Var.b.invalidate();
                fd5Var.h1.invalidate();
                fd5Var.F1.invalidate();
                break;
            case 5:
                ge5 ge5Var3 = (ge5) obj2;
                ge5 ge5Var4 = (ge5) obj;
                ge5Var4.setScaleX(1.0f);
                ge5Var4.setScaleY(1.0f);
                ge5Var4.setAlpha(1.0f);
                if (this.b) {
                    ge5Var3.y.removeView(ge5Var4);
                    ge5Var3.e();
                }
                ge5Var4.setVisibility(8);
                break;
            case 6:
                vsa vsaVar = (vsa) obj;
                tl6 tl6Var = (tl6) obj2;
                if (!tl6Var.K && this.b) {
                    tl6Var.K1(true, true);
                }
                vsaVar.setVisibility(8);
                vsaVar.g();
                vsaVar.setX(0.0f);
                break;
            case 7:
                pn8 pn8Var = (pn8) obj2;
                pn8Var.E = this.b ? 1.0f : 0.0f;
                pn8Var.c.invalidate();
                pn8Var.d.invalidate();
                pn8Var.e();
                hn8 hn8Var = (hn8) obj;
                if (hn8Var != null) {
                    hn8Var.run();
                    break;
                }
                break;
            case 8:
                u49 u49Var = (u49) obj2;
                if (u49Var.U == animator) {
                    u49Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            case 9:
                c59 c59Var = (c59) obj2;
                c59Var.m0();
                c59Var.d.setReveal(this.b ? 1.0f : 0.0f);
                ((Runnable) obj).run();
                break;
            case 10:
                ((nw9) obj2).P.k0 = null;
                if (!this.b && (vv9Var = (vv9) obj) != null) {
                    vv9Var.run();
                    break;
                }
                break;
            case 11:
                wz9 wz9Var = (wz9) obj2;
                f = this.b ? 1.0f : 0.0f;
                wz9Var.r = f;
                wz9Var.E.setScaleX(pl.T1(0.8f, 1.0f, f));
                wz9Var.E.setScaleY(pl.T1(0.8f, 1.0f, wz9Var.r));
                wz9Var.E.setAlpha(wz9Var.r);
                wz9Var.s.invalidate();
                wz9Var.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    pl.e3(runnable);
                    break;
                }
                break;
            case 12:
                v3a v3aVar = (v3a) obj2;
                v3aVar.s = this.b ? 1.0f : 0.0f;
                v3aVar.b.invalidate();
                v3aVar.c.invalidate();
                v3aVar.e();
                TextView textView = v3aVar.E;
                if (textView != null) {
                    textView.setAlpha(v3aVar.s);
                }
                if (v3aVar.T) {
                    v3aVar.O.invalidate();
                }
                if (!v3aVar.T && (u3aVar = v3aVar.O) != null && u3aVar.getSeekBarWaveform() != null) {
                    i4a seekBarWaveform = v3aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = v3aVar.s;
                    md2 md2Var2 = seekBarWaveform.n;
                    if (md2Var2 != null) {
                        md2Var2.invalidate();
                    }
                }
                q3a q3aVar = (q3a) obj;
                if (q3aVar != null) {
                    q3aVar.run();
                    break;
                }
                break;
            case 13:
                feb febVar = (feb) obj2;
                u1 u1Var = febVar.c;
                f = this.b ? 1.0f : 0.0f;
                febVar.E = f;
                u1Var.setAlpha(f);
                u1Var.setScaleX(pl.T1(0.9f, 1.0f, febVar.E));
                u1Var.setScaleY(pl.T1(0.9f, 1.0f, febVar.E));
                febVar.b.invalidate();
                zdb zdbVar = (zdb) obj;
                if (zdbVar != null) {
                    pl.e3(zdbVar);
                    break;
                }
                break;
            case 14:
                ((ohb) obj2).n0();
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
                r88 r88Var = (r88) obj;
                if (r88Var != null) {
                    r88Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dx(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public /* synthetic */ dx(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
