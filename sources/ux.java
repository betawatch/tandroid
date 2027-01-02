// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ux extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ux(Object obj, Object obj2, boolean z, byte b) {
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
        gq9 gq9Var;
        float f;
        xx9 xx9Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                wx wxVar = (wx) obj2;
                wxVar.y = this.b ? 1.0f : 0.0f;
                if (!wxVar.n) {
                    wxVar.A();
                }
                wxVar.u();
                b1 b1Var = (b1) obj;
                if (b1Var != null) {
                    b1Var.run();
                }
                wxVar.r();
                break;
            case 1:
                ku1 ku1Var = (ku1) obj2;
                if (!this.b) {
                    Bitmap bitmap = ku1Var.a9;
                    if (bitmap != null) {
                        ku1Var.b9 = null;
                        ku1Var.c9 = null;
                        bitmap.recycle();
                        ku1Var.a9 = null;
                    }
                    nb2 nb2Var = (nb2) obj;
                    if (nb2Var != null) {
                        nb2Var.invalidate();
                    }
                    ku1Var.ac(null);
                    ku1Var.l9 = null;
                    ku1Var.q1.invalidate();
                    ku1Var.E0.invalidate();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                ((b92) obj2).S.setVisibility(this.b ? 0 : 8);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).setTranslationY(0.0f);
                }
                break;
            case 3:
                super.onAnimationEnd(animator);
                j43 j43Var = (j43) obj2;
                j43Var.F.remove((ValueAnimator) obj);
                j43Var.a(this.b);
                break;
            case 4:
                vb5 vb5Var = (vb5) obj2;
                la5 la5Var = vb5Var.r4;
                uc5 uc5Var = (uc5) obj;
                if (uc5Var != null) {
                    uc5Var.f = false;
                }
                jq7.f(vb5Var.m1.a).j(vb5Var.R4);
                vb5Var.Q4 = false;
                boolean z = this.b;
                float f2 = z ? 1.0f : 0.0f;
                vb5Var.V3 = f2;
                vb5Var.S3.n = f2;
                if (z) {
                    la5Var.setAlpha(1.0f);
                    la5Var.setScaleX(1.0f);
                    la5Var.setScaleY(1.0f);
                    la5Var.setTranslationX(0.0f);
                    la5Var.setTranslationY(0.0f);
                } else {
                    vb5Var.K4.setAlpha(0);
                    vb5Var.N0();
                    if (vb5Var.W3.getParent() != null) {
                        vb5Var.b.removeView(vb5Var.W3);
                    }
                    vb5Var.W3 = null;
                    la5Var.setVisibility(8);
                    vb5Var.X3 = false;
                    vb5Var.Q1.X = true;
                    vb5Var.T3.setVisibility(8);
                    if (vb5Var.k2) {
                        vb5Var.k2 = false;
                        vb5Var.z0(true);
                    }
                    uc5 uc5Var2 = vb5Var.N4;
                    if (uc5Var2 != null) {
                        uc5Var2.a.setRoundCorners(0.0f);
                    }
                }
                vb5Var.E0();
                vb5Var.b.invalidate();
                vb5Var.k1.invalidate();
                vb5Var.I1.invalidate();
                break;
            case 5:
                uc5 uc5Var3 = (uc5) obj2;
                uc5 uc5Var4 = (uc5) obj;
                uc5Var4.setScaleX(1.0f);
                uc5Var4.setScaleY(1.0f);
                uc5Var4.setAlpha(1.0f);
                if (this.b) {
                    uc5Var3.y.removeView(uc5Var4);
                    uc5Var3.e();
                }
                uc5Var4.setVisibility(8);
                break;
            case 6:
                mla mlaVar = (mla) obj;
                pj6 pj6Var = (pj6) obj2;
                if (!pj6Var.N && this.b) {
                    pj6Var.b2(true, true);
                }
                mlaVar.setVisibility(8);
                mlaVar.f();
                mlaVar.setX(0.0f);
                break;
            case 7:
                tk8 tk8Var = (tk8) obj2;
                tk8Var.H = this.b ? 1.0f : 0.0f;
                tk8Var.c.invalidate();
                tk8Var.d.invalidate();
                tk8Var.e();
                lk8 lk8Var = (lk8) obj;
                if (lk8Var != null) {
                    lk8Var.run();
                    break;
                }
                break;
            case 8:
                a19 a19Var = (a19) obj2;
                if (a19Var.a0 == animator) {
                    a19Var.a0 = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            case 9:
                h19 h19Var = (h19) obj2;
                h19Var.u0();
                h19Var.d.setReveal(this.b ? 1.0f : 0.0f);
                ((Runnable) obj).run();
                break;
            case 10:
                ((uq9) obj2).S.n0 = null;
                if (!this.b && (gq9Var = (gq9) obj) != null) {
                    gq9Var.run();
                    break;
                }
                break;
            case 11:
                fu9 fu9Var = (fu9) obj2;
                f = this.b ? 1.0f : 0.0f;
                fu9Var.r = f;
                fu9Var.H.setScaleX(pm.V1(0.8f, 1.0f, f));
                fu9Var.H.setScaleY(pm.V1(0.8f, 1.0f, fu9Var.r));
                fu9Var.H.setAlpha(fu9Var.r);
                fu9Var.s.invalidate();
                fu9Var.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    pm.h3(runnable);
                    break;
                }
                break;
            case 12:
                yx9 yx9Var = (yx9) obj2;
                yx9Var.s = this.b ? 1.0f : 0.0f;
                yx9Var.b.invalidate();
                yx9Var.c.invalidate();
                yx9Var.e();
                TextView textView = yx9Var.H;
                if (textView != null) {
                    textView.setAlpha(yx9Var.s);
                }
                if (yx9Var.W) {
                    yx9Var.R.invalidate();
                }
                if (!yx9Var.W && (xx9Var = yx9Var.R) != null && xx9Var.getSeekBarWaveform() != null) {
                    oy9 seekBarWaveform = yx9Var.R.getSeekBarWaveform();
                    seekBarWaveform.L = yx9Var.s;
                    nb2 nb2Var2 = seekBarWaveform.n;
                    if (nb2Var2 != null) {
                        nb2Var2.invalidate();
                    }
                }
                sx9 sx9Var = (sx9) obj;
                if (sx9Var != null) {
                    sx9Var.run();
                    break;
                }
                break;
            case 13:
                b6b b6bVar = (b6b) obj2;
                t1 t1Var = b6bVar.c;
                f = this.b ? 1.0f : 0.0f;
                b6bVar.H = f;
                t1Var.setAlpha(f);
                t1Var.setScaleX(pm.V1(0.9f, 1.0f, b6bVar.H));
                t1Var.setScaleY(pm.V1(0.9f, 1.0f, b6bVar.H));
                b6bVar.b.invalidate();
                v5b v5bVar = (v5b) obj;
                if (v5bVar != null) {
                    pm.h3(v5bVar);
                    break;
                }
                break;
            case 14:
                ((e9b) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    break;
                }
                break;
            default:
                p0f p0fVar = (p0f) obj2;
                p0fVar.y = this.b ? 1.0f : 0.0f;
                p0fVar.b.invalidate();
                p0fVar.c.invalidate();
                p0fVar.e();
                hu7 hu7Var = (hu7) obj;
                if (hu7Var != null) {
                    hu7Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ux(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public /* synthetic */ ux(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
