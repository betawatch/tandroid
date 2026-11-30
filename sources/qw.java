// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qw extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qw(Object obj, Object obj2, boolean z, byte b) {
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
        cu9 cu9Var;
        float f;
        b2a b2aVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                sw swVar = (sw) obj2;
                swVar.y = this.b ? 1.0f : 0.0f;
                if (!swVar.n) {
                    swVar.A();
                }
                swVar.u();
                c1 c1Var = (c1) obj;
                if (c1Var != null) {
                    c1Var.run();
                }
                swVar.r();
                break;
            case 1:
                cv1 cv1Var = (cv1) obj2;
                if (!this.b) {
                    Bitmap bitmap = cv1Var.T8;
                    if (bitmap != null) {
                        cv1Var.U8 = null;
                        cv1Var.V8 = null;
                        bitmap.recycle();
                        cv1Var.T8 = null;
                    }
                    fc2 fc2Var = (fc2) obj;
                    if (fc2Var != null) {
                        fc2Var.invalidate();
                    }
                    cv1Var.Mb(null);
                    cv1Var.e9 = null;
                    cv1Var.m1.invalidate();
                    cv1Var.A0.invalidate();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                ((n92) obj2).O.setVisibility(this.b ? 0 : 8);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).setTranslationY(0.0f);
                }
                break;
            case 3:
                super.onAnimationEnd(animator);
                p53 p53Var = (p53) obj2;
                p53Var.F.remove((ValueAnimator) obj);
                p53Var.a(this.b);
                break;
            case 4:
                lb5 lb5Var = (lb5) obj2;
                l95 l95Var = lb5Var.s4;
                mc5 mc5Var = (mc5) obj;
                if (mc5Var != null) {
                    mc5Var.f = false;
                }
                lq7.f(lb5Var.n1.a).j(lb5Var.S4);
                lb5Var.R4 = false;
                boolean z = this.b;
                float f2 = z ? 1.0f : 0.0f;
                lb5Var.W3 = f2;
                lb5Var.T3.n = f2;
                if (z) {
                    l95Var.setAlpha(1.0f);
                    l95Var.setScaleX(1.0f);
                    l95Var.setScaleY(1.0f);
                    l95Var.setTranslationX(0.0f);
                    l95Var.setTranslationY(0.0f);
                } else {
                    lb5Var.L4.setAlpha(0);
                    lb5Var.S0();
                    if (lb5Var.X3.getParent() != null) {
                        lb5Var.b.removeView(lb5Var.X3);
                    }
                    lb5Var.X3 = null;
                    l95Var.setVisibility(8);
                    lb5Var.Y3 = false;
                    lb5Var.R1.X = true;
                    lb5Var.U3.setVisibility(8);
                    if (lb5Var.l2) {
                        lb5Var.l2 = false;
                        lb5Var.E0(true);
                    }
                    mc5 mc5Var2 = lb5Var.O4;
                    if (mc5Var2 != null) {
                        mc5Var2.a.setRoundCorners(0.0f);
                    }
                }
                lb5Var.J0();
                lb5Var.b.invalidate();
                lb5Var.l1.invalidate();
                lb5Var.J1.invalidate();
                break;
            case 5:
                mc5 mc5Var3 = (mc5) obj2;
                mc5 mc5Var4 = (mc5) obj;
                mc5Var4.setScaleX(1.0f);
                mc5Var4.setScaleY(1.0f);
                mc5Var4.setAlpha(1.0f);
                if (this.b) {
                    mc5Var3.y.removeView(mc5Var4);
                    mc5Var3.e();
                }
                mc5Var4.setVisibility(8);
                break;
            case 6:
                xqa xqaVar = (xqa) obj;
                ak6 ak6Var = (ak6) obj2;
                if (!ak6Var.K && this.b) {
                    ak6Var.J1(true, true);
                }
                xqaVar.setVisibility(8);
                xqaVar.g();
                xqaVar.setX(0.0f);
                break;
            case 7:
                ul8 ul8Var = (ul8) obj2;
                ul8Var.E = this.b ? 1.0f : 0.0f;
                ul8Var.c.invalidate();
                ul8Var.d.invalidate();
                ul8Var.e();
                ml8 ml8Var = (ml8) obj;
                if (ml8Var != null) {
                    ml8Var.run();
                    break;
                }
                break;
            case 8:
                x29 x29Var = (x29) obj2;
                if (x29Var.U == animator) {
                    x29Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            case 9:
                h39 h39Var = (h39) obj2;
                h39Var.l0();
                h39Var.d.setReveal(this.b ? 1.0f : 0.0f);
                ((Runnable) obj).run();
                break;
            case 10:
                ((uu9) obj2).P.k0 = null;
                if (!this.b && (cu9Var = (cu9) obj) != null) {
                    cu9Var.run();
                    break;
                }
                break;
            case 11:
                dy9 dy9Var = (dy9) obj2;
                f = this.b ? 1.0f : 0.0f;
                dy9Var.r = f;
                dy9Var.E.setScaleX(hl.S1(0.8f, 1.0f, f));
                dy9Var.E.setScaleY(hl.S1(0.8f, 1.0f, dy9Var.r));
                dy9Var.E.setAlpha(dy9Var.r);
                dy9Var.s.invalidate();
                dy9Var.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    hl.d3(runnable);
                    break;
                }
                break;
            case 12:
                c2a c2aVar = (c2a) obj2;
                c2aVar.s = this.b ? 1.0f : 0.0f;
                c2aVar.b.invalidate();
                c2aVar.c.invalidate();
                c2aVar.e();
                TextView textView = c2aVar.E;
                if (textView != null) {
                    textView.setAlpha(c2aVar.s);
                }
                if (c2aVar.T) {
                    c2aVar.O.invalidate();
                }
                if (!c2aVar.T && (b2aVar = c2aVar.O) != null && b2aVar.getSeekBarWaveform() != null) {
                    p2a seekBarWaveform = c2aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = c2aVar.s;
                    fc2 fc2Var2 = seekBarWaveform.n;
                    if (fc2Var2 != null) {
                        fc2Var2.invalidate();
                    }
                }
                x1a x1aVar = (x1a) obj;
                if (x1aVar != null) {
                    x1aVar.run();
                    break;
                }
                break;
            case 13:
                icb icbVar = (icb) obj2;
                u1 u1Var = icbVar.c;
                f = this.b ? 1.0f : 0.0f;
                icbVar.E = f;
                u1Var.setAlpha(f);
                u1Var.setScaleX(hl.S1(0.9f, 1.0f, icbVar.E));
                u1Var.setScaleY(hl.S1(0.9f, 1.0f, icbVar.E));
                icbVar.b.invalidate();
                ccb ccbVar = (ccb) obj;
                if (ccbVar != null) {
                    hl.d3(ccbVar);
                    break;
                }
                break;
            case 14:
                ((qfb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    break;
                }
                break;
            default:
                ixb ixbVar = (ixb) obj2;
                ixbVar.y = this.b ? 1.0f : 0.0f;
                ixbVar.b.invalidate();
                ixbVar.c.invalidate();
                ixbVar.e();
                x68 x68Var = (x68) obj;
                if (x68Var != null) {
                    x68Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qw(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public /* synthetic */ qw(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
