// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        vv9 vv9Var;
        float f;
        u3a u3aVar;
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
                ed5 ed5Var = (ed5) obj2;
                db5 db5Var = ed5Var.o4;
                fe5 fe5Var = (fe5) obj;
                if (fe5Var != null) {
                    fe5Var.f = false;
                }
                es7.f(ed5Var.j1.a).j(ed5Var.O4);
                ed5Var.N4 = false;
                boolean z = this.b;
                float f2 = z ? 1.0f : 0.0f;
                ed5Var.S3 = f2;
                ed5Var.P3.n = f2;
                if (z) {
                    db5Var.setAlpha(1.0f);
                    db5Var.setScaleX(1.0f);
                    db5Var.setScaleY(1.0f);
                    db5Var.setTranslationX(0.0f);
                    db5Var.setTranslationY(0.0f);
                } else {
                    ed5Var.H4.setAlpha(0);
                    ed5Var.M0();
                    if (ed5Var.T3.getParent() != null) {
                        ed5Var.b.removeView(ed5Var.T3);
                    }
                    ed5Var.T3 = null;
                    db5Var.setVisibility(8);
                    ed5Var.U3 = false;
                    ed5Var.N1.X = true;
                    ed5Var.Q3.setVisibility(8);
                    if (ed5Var.h2) {
                        ed5Var.h2 = false;
                        ed5Var.y0(true);
                    }
                    fe5 fe5Var2 = ed5Var.K4;
                    if (fe5Var2 != null) {
                        fe5Var2.a.setRoundCorners(0.0f);
                    }
                }
                ed5Var.D0();
                ed5Var.b.invalidate();
                ed5Var.h1.invalidate();
                ed5Var.F1.invalidate();
                break;
            case 5:
                fe5 fe5Var3 = (fe5) obj2;
                fe5 fe5Var4 = (fe5) obj;
                fe5Var4.setScaleX(1.0f);
                fe5Var4.setScaleY(1.0f);
                fe5Var4.setAlpha(1.0f);
                if (this.b) {
                    fe5Var3.y.removeView(fe5Var4);
                    fe5Var3.e();
                }
                fe5Var4.setVisibility(8);
                break;
            case 6:
                vsa vsaVar = (vsa) obj;
                sl6 sl6Var = (sl6) obj2;
                if (!sl6Var.K && this.b) {
                    sl6Var.K1(true, true);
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
                wz9Var.E.setScaleX(ol.S1(0.8f, 1.0f, f));
                wz9Var.E.setScaleY(ol.S1(0.8f, 1.0f, wz9Var.r));
                wz9Var.E.setAlpha(wz9Var.r);
                wz9Var.s.invalidate();
                wz9Var.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    ol.d3(runnable);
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
                    ld2 ld2Var2 = seekBarWaveform.n;
                    if (ld2Var2 != null) {
                        ld2Var2.invalidate();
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
                u1Var.setScaleX(ol.S1(0.9f, 1.0f, febVar.E));
                u1Var.setScaleY(ol.S1(0.9f, 1.0f, febVar.E));
                febVar.b.invalidate();
                zdb zdbVar = (zdb) obj;
                if (zdbVar != null) {
                    ol.d3(zdbVar);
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
                jzb jzbVar = (jzb) obj2;
                jzbVar.y = this.b ? 1.0f : 0.0f;
                jzbVar.b.invalidate();
                jzbVar.c.invalidate();
                jzbVar.e();
                r88 r88Var = (r88) obj;
                if (r88Var != null) {
                    r88Var.run();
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
