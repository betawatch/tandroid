// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
        m8a m8aVar;
        float f;
        oga ogaVar;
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
                yx1 yx1Var = (yx1) obj2;
                if (!this.b) {
                    Bitmap bitmap = yx1Var.Z8;
                    if (bitmap != null) {
                        yx1Var.a9 = null;
                        yx1Var.b9 = null;
                        bitmap.recycle();
                        yx1Var.Z8 = null;
                    }
                    eg2 eg2Var = (eg2) obj;
                    if (eg2Var != null) {
                        eg2Var.invalidate();
                    }
                    yx1Var.Wb(null);
                    yx1Var.k9 = null;
                    yx1Var.q1.invalidate();
                    yx1Var.E0.invalidate();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                ((jd2) obj2).S.setVisibility(this.b ? 0 : 8);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).setTranslationY(0.0f);
                }
                break;
            case 3:
                super.onAnimationEnd(animator);
                ga3 ga3Var = (ga3) obj2;
                ga3Var.F.remove((ValueAnimator) obj);
                ga3Var.a(this.b);
                break;
            case 4:
                yl5 yl5Var = (yl5) obj2;
                xj5 xj5Var = yl5Var.r4;
                ym5 ym5Var = (ym5) obj;
                if (ym5Var != null) {
                    ym5Var.f = false;
                }
                j38.f(yl5Var.m1.a).j(yl5Var.R4);
                yl5Var.Q4 = false;
                boolean z = this.b;
                float f2 = z ? 1.0f : 0.0f;
                yl5Var.V3 = f2;
                yl5Var.S3.n = f2;
                if (z) {
                    xj5Var.setAlpha(1.0f);
                    xj5Var.setScaleX(1.0f);
                    xj5Var.setScaleY(1.0f);
                    xj5Var.setTranslationX(0.0f);
                    xj5Var.setTranslationY(0.0f);
                } else {
                    yl5Var.K4.setAlpha(0);
                    yl5Var.N0();
                    if (yl5Var.W3.getParent() != null) {
                        yl5Var.b.removeView(yl5Var.W3);
                    }
                    yl5Var.W3 = null;
                    xj5Var.setVisibility(8);
                    yl5Var.X3 = false;
                    yl5Var.Q1.X = true;
                    yl5Var.T3.setVisibility(8);
                    if (yl5Var.k2) {
                        yl5Var.k2 = false;
                        yl5Var.z0(true);
                    }
                    ym5 ym5Var2 = yl5Var.N4;
                    if (ym5Var2 != null) {
                        ym5Var2.a.setRoundCorners(0.0f);
                    }
                }
                yl5Var.E0();
                yl5Var.b.invalidate();
                yl5Var.k1.invalidate();
                yl5Var.I1.invalidate();
                break;
            case 5:
                ym5 ym5Var3 = (ym5) obj2;
                ym5 ym5Var4 = (ym5) obj;
                ym5Var4.setScaleX(1.0f);
                ym5Var4.setScaleY(1.0f);
                ym5Var4.setAlpha(1.0f);
                if (this.b) {
                    ym5Var3.y.removeView(ym5Var4);
                    ym5Var3.e();
                }
                ym5Var4.setVisibility(8);
                break;
            case 6:
                o6b o6bVar = (o6b) obj;
                ev6 ev6Var = (ev6) obj2;
                if (!ev6Var.N && this.b) {
                    ev6Var.b2(true, true);
                }
                o6bVar.setVisibility(8);
                o6bVar.g();
                o6bVar.setX(0.0f);
                break;
            case 7:
                kz8 kz8Var = (kz8) obj2;
                kz8Var.H = this.b ? 1.0f : 0.0f;
                kz8Var.c.invalidate();
                kz8Var.d.invalidate();
                kz8Var.e();
                cz8 cz8Var = (cz8) obj;
                if (cz8Var != null) {
                    cz8Var.run();
                    break;
                }
                break;
            case 8:
                eh9 eh9Var = (eh9) obj2;
                if (eh9Var.a0 == animator) {
                    eh9Var.a0 = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            case 9:
                mh9 mh9Var = (mh9) obj2;
                mh9Var.t0();
                mh9Var.d.setReveal(this.b ? 1.0f : 0.0f);
                ((Runnable) obj).run();
                break;
            case 10:
                ((e9a) obj2).S.n0 = null;
                if (!this.b && (m8aVar = (m8a) obj) != null) {
                    m8aVar.run();
                    break;
                }
                break;
            case 11:
                qca qcaVar = (qca) obj2;
                f = this.b ? 1.0f : 0.0f;
                qcaVar.r = f;
                qcaVar.H.setScaleX(cn.V1(0.8f, 1.0f, f));
                qcaVar.H.setScaleY(cn.V1(0.8f, 1.0f, qcaVar.r));
                qcaVar.H.setAlpha(qcaVar.r);
                qcaVar.s.invalidate();
                qcaVar.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    cn.g3(runnable);
                    break;
                }
                break;
            case 12:
                pga pgaVar = (pga) obj2;
                pgaVar.s = this.b ? 1.0f : 0.0f;
                pgaVar.b.invalidate();
                pgaVar.c.invalidate();
                pgaVar.e();
                TextView textView = pgaVar.H;
                if (textView != null) {
                    textView.setAlpha(pgaVar.s);
                }
                if (pgaVar.W) {
                    pgaVar.R.invalidate();
                }
                if (!pgaVar.W && (ogaVar = pgaVar.R) != null && ogaVar.getSeekBarWaveform() != null) {
                    gha seekBarWaveform = pgaVar.R.getSeekBarWaveform();
                    seekBarWaveform.L = pgaVar.s;
                    eg2 eg2Var2 = seekBarWaveform.n;
                    if (eg2Var2 != null) {
                        eg2Var2.invalidate();
                    }
                }
                kga kgaVar = (kga) obj;
                if (kgaVar != null) {
                    kgaVar.run();
                    break;
                }
                break;
            case 13:
                ksb ksbVar = (ksb) obj2;
                t1 t1Var = ksbVar.c;
                f = this.b ? 1.0f : 0.0f;
                ksbVar.H = f;
                t1Var.setAlpha(f);
                t1Var.setScaleX(cn.V1(0.9f, 1.0f, ksbVar.H));
                t1Var.setScaleY(cn.V1(0.9f, 1.0f, ksbVar.H));
                ksbVar.b.invalidate();
                esb esbVar = (esb) obj;
                if (esbVar != null) {
                    cn.g3(esbVar);
                    break;
                }
                break;
            case 14:
                ((svb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    break;
                }
                break;
            default:
                kec kecVar = (kec) obj2;
                kecVar.y = this.b ? 1.0f : 0.0f;
                kecVar.b.invalidate();
                kecVar.c.invalidate();
                kecVar.e();
                ad8 ad8Var = (ad8) obj;
                if (ad8Var != null) {
                    ad8Var.run();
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
