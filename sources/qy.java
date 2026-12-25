// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qy extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qy(Object obj, Object obj2, boolean z, byte b) {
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
        m7a m7aVar;
        float f;
        pfa pfaVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                sy syVar = (sy) obj2;
                syVar.y = this.b ? 1.0f : 0.0f;
                if (!syVar.n) {
                    syVar.A();
                }
                syVar.u();
                b1 b1Var = (b1) obj;
                if (b1Var != null) {
                    b1Var.run();
                }
                syVar.r();
                break;
            case 1:
                wx1 wx1Var = (wx1) obj2;
                if (!this.b) {
                    Bitmap bitmap = wx1Var.Z8;
                    if (bitmap != null) {
                        wx1Var.a9 = null;
                        wx1Var.b9 = null;
                        bitmap.recycle();
                        wx1Var.Z8 = null;
                    }
                    dg2 dg2Var = (dg2) obj;
                    if (dg2Var != null) {
                        dg2Var.invalidate();
                    }
                    wx1Var.Xb(null);
                    wx1Var.k9 = null;
                    wx1Var.q1.invalidate();
                    wx1Var.E0.invalidate();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                ((id2) obj2).S.setVisibility(this.b ? 0 : 8);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).setTranslationY(0.0f);
                }
                break;
            case 3:
                super.onAnimationEnd(animator);
                ea3 ea3Var = (ea3) obj2;
                ea3Var.F.remove((ValueAnimator) obj);
                ea3Var.a(this.b);
                break;
            case 4:
                ul5 ul5Var = (ul5) obj2;
                tj5 tj5Var = ul5Var.r4;
                um5 um5Var = (um5) obj;
                if (um5Var != null) {
                    um5Var.f = false;
                }
                v28.f(ul5Var.m1.a).j(ul5Var.R4);
                ul5Var.Q4 = false;
                boolean z = this.b;
                float f2 = z ? 1.0f : 0.0f;
                ul5Var.V3 = f2;
                ul5Var.S3.n = f2;
                if (z) {
                    tj5Var.setAlpha(1.0f);
                    tj5Var.setScaleX(1.0f);
                    tj5Var.setScaleY(1.0f);
                    tj5Var.setTranslationX(0.0f);
                    tj5Var.setTranslationY(0.0f);
                } else {
                    ul5Var.K4.setAlpha(0);
                    ul5Var.N0();
                    if (ul5Var.W3.getParent() != null) {
                        ul5Var.b.removeView(ul5Var.W3);
                    }
                    ul5Var.W3 = null;
                    tj5Var.setVisibility(8);
                    ul5Var.X3 = false;
                    ul5Var.Q1.X = true;
                    ul5Var.T3.setVisibility(8);
                    if (ul5Var.k2) {
                        ul5Var.k2 = false;
                        ul5Var.z0(true);
                    }
                    um5 um5Var2 = ul5Var.N4;
                    if (um5Var2 != null) {
                        um5Var2.a.setRoundCorners(0.0f);
                    }
                }
                ul5Var.E0();
                ul5Var.b.invalidate();
                ul5Var.k1.invalidate();
                ul5Var.I1.invalidate();
                break;
            case 5:
                um5 um5Var3 = (um5) obj2;
                um5 um5Var4 = (um5) obj;
                um5Var4.setScaleX(1.0f);
                um5Var4.setScaleY(1.0f);
                um5Var4.setAlpha(1.0f);
                if (this.b) {
                    um5Var3.y.removeView(um5Var4);
                    um5Var3.e();
                }
                um5Var4.setVisibility(8);
                break;
            case 6:
                p5b p5bVar = (p5b) obj;
                bv6 bv6Var = (bv6) obj2;
                if (!bv6Var.N && this.b) {
                    bv6Var.b2(true, true);
                }
                p5bVar.setVisibility(8);
                p5bVar.g();
                p5bVar.setX(0.0f);
                break;
            case 7:
                ky8 ky8Var = (ky8) obj2;
                ky8Var.H = this.b ? 1.0f : 0.0f;
                ky8Var.c.invalidate();
                ky8Var.d.invalidate();
                ky8Var.e();
                cy8 cy8Var = (cy8) obj;
                if (cy8Var != null) {
                    cy8Var.run();
                    break;
                }
                break;
            case 8:
                dg9 dg9Var = (dg9) obj2;
                if (dg9Var.a0 == animator) {
                    dg9Var.a0 = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            case 9:
                ng9 ng9Var = (ng9) obj2;
                ng9Var.t0();
                ng9Var.d.setReveal(this.b ? 1.0f : 0.0f);
                ((Runnable) obj).run();
                break;
            case 10:
                ((e8a) obj2).S.n0 = null;
                if (!this.b && (m7aVar = (m7a) obj) != null) {
                    m7aVar.run();
                    break;
                }
                break;
            case 11:
                qba qbaVar = (qba) obj2;
                f = this.b ? 1.0f : 0.0f;
                qbaVar.r = f;
                qbaVar.H.setScaleX(cn.V1(0.8f, 1.0f, f));
                qbaVar.H.setScaleY(cn.V1(0.8f, 1.0f, qbaVar.r));
                qbaVar.H.setAlpha(qbaVar.r);
                qbaVar.s.invalidate();
                qbaVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    cn.g3(runnable);
                    break;
                }
                break;
            case 12:
                qfa qfaVar = (qfa) obj2;
                qfaVar.s = this.b ? 1.0f : 0.0f;
                qfaVar.b.invalidate();
                qfaVar.c.invalidate();
                qfaVar.e();
                TextView textView = qfaVar.H;
                if (textView != null) {
                    textView.setAlpha(qfaVar.s);
                }
                if (qfaVar.W) {
                    qfaVar.R.invalidate();
                }
                if (!qfaVar.W && (pfaVar = qfaVar.R) != null && pfaVar.getSeekBarWaveform() != null) {
                    gga seekBarWaveform = qfaVar.R.getSeekBarWaveform();
                    seekBarWaveform.L = qfaVar.s;
                    dg2 dg2Var2 = seekBarWaveform.n;
                    if (dg2Var2 != null) {
                        dg2Var2.invalidate();
                    }
                }
                kfa kfaVar = (kfa) obj;
                if (kfaVar != null) {
                    kfaVar.run();
                    break;
                }
                break;
            case 13:
                mrb mrbVar = (mrb) obj2;
                t1 t1Var = mrbVar.c;
                f = this.b ? 1.0f : 0.0f;
                mrbVar.H = f;
                t1Var.setAlpha(f);
                t1Var.setScaleX(cn.V1(0.9f, 1.0f, mrbVar.H));
                t1Var.setScaleY(cn.V1(0.9f, 1.0f, mrbVar.H));
                mrbVar.b.invalidate();
                frb frbVar = (frb) obj;
                if (frbVar != null) {
                    cn.g3(frbVar);
                    break;
                }
                break;
            case 14:
                ((uub) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    break;
                }
                break;
            default:
                adc adcVar = (adc) obj2;
                adcVar.y = this.b ? 1.0f : 0.0f;
                adcVar.b.invalidate();
                adcVar.c.invalidate();
                adcVar.e();
                mj8 mj8Var = (mj8) obj;
                if (mj8Var != null) {
                    mj8Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qy(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public /* synthetic */ qy(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
