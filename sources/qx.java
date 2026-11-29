// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qx extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qx(Object obj, Object obj2, boolean z, byte b) {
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
        dt9 dt9Var;
        float f;
        c1a c1aVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                sx sxVar = (sx) obj2;
                sxVar.y = this.b ? 1.0f : 0.0f;
                if (!sxVar.n) {
                    sxVar.A();
                }
                sxVar.u();
                c1 c1Var = (c1) obj;
                if (c1Var != null) {
                    c1Var.run();
                }
                sxVar.r();
                break;
            case 1:
                zv1 zv1Var = (zv1) obj2;
                if (!this.b) {
                    Bitmap bitmap = zv1Var.S8;
                    if (bitmap != null) {
                        zv1Var.T8 = null;
                        zv1Var.U8 = null;
                        bitmap.recycle();
                        zv1Var.S8 = null;
                    }
                    bd2 bd2Var = (bd2) obj;
                    if (bd2Var != null) {
                        bd2Var.invalidate();
                    }
                    zv1Var.Nb(null);
                    zv1Var.d9 = null;
                    zv1Var.m1.invalidate();
                    zv1Var.A0.invalidate();
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                ((ja2) obj2).O.setVisibility(this.b ? 0 : 8);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).setTranslationY(0.0f);
                }
                break;
            case 3:
                super.onAnimationEnd(animator);
                l63 l63Var = (l63) obj2;
                l63Var.F.remove((ValueAnimator) obj);
                l63Var.a(this.b);
                break;
            case 4:
                db5 db5Var = (db5) obj2;
                c95 c95Var = db5Var.s4;
                ec5 ec5Var = (ec5) obj;
                if (ec5Var != null) {
                    ec5Var.f = false;
                }
                op7.f(db5Var.n1.a).j(db5Var.S4);
                db5Var.R4 = false;
                boolean z = this.b;
                float f2 = z ? 1.0f : 0.0f;
                db5Var.W3 = f2;
                db5Var.T3.n = f2;
                if (z) {
                    c95Var.setAlpha(1.0f);
                    c95Var.setScaleX(1.0f);
                    c95Var.setScaleY(1.0f);
                    c95Var.setTranslationX(0.0f);
                    c95Var.setTranslationY(0.0f);
                } else {
                    db5Var.L4.setAlpha(0);
                    db5Var.S0();
                    if (db5Var.X3.getParent() != null) {
                        db5Var.b.removeView(db5Var.X3);
                    }
                    db5Var.X3 = null;
                    c95Var.setVisibility(8);
                    db5Var.Y3 = false;
                    db5Var.R1.X = true;
                    db5Var.U3.setVisibility(8);
                    if (db5Var.l2) {
                        db5Var.l2 = false;
                        db5Var.E0(true);
                    }
                    ec5 ec5Var2 = db5Var.O4;
                    if (ec5Var2 != null) {
                        ec5Var2.a.setRoundCorners(0.0f);
                    }
                }
                db5Var.J0();
                db5Var.b.invalidate();
                db5Var.l1.invalidate();
                db5Var.J1.invalidate();
                break;
            case 5:
                ec5 ec5Var3 = (ec5) obj2;
                ec5 ec5Var4 = (ec5) obj;
                ec5Var4.setScaleX(1.0f);
                ec5Var4.setScaleY(1.0f);
                ec5Var4.setAlpha(1.0f);
                if (this.b) {
                    ec5Var3.y.removeView(ec5Var4);
                    ec5Var3.e();
                }
                ec5Var4.setVisibility(8);
                break;
            case 6:
                ypa ypaVar = (ypa) obj;
                rj6 rj6Var = (rj6) obj2;
                if (!rj6Var.K && this.b) {
                    rj6Var.K1(true, true);
                }
                ypaVar.setVisibility(8);
                ypaVar.g();
                ypaVar.setX(0.0f);
                break;
            case 7:
                vk8 vk8Var = (vk8) obj2;
                vk8Var.E = this.b ? 1.0f : 0.0f;
                vk8Var.c.invalidate();
                vk8Var.d.invalidate();
                vk8Var.e();
                nk8 nk8Var = (nk8) obj;
                if (nk8Var != null) {
                    nk8Var.run();
                    break;
                }
                break;
            case 8:
                y19 y19Var = (y19) obj2;
                if (y19Var.U == animator) {
                    y19Var.U = null;
                }
                if (!this.b) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            case 9:
                i29 i29Var = (i29) obj2;
                i29Var.m0();
                i29Var.d.setReveal(this.b ? 1.0f : 0.0f);
                ((Runnable) obj).run();
                break;
            case 10:
                ((vt9) obj2).P.k0 = null;
                if (!this.b && (dt9Var = (dt9) obj) != null) {
                    dt9Var.run();
                    break;
                }
                break;
            case 11:
                ex9 ex9Var = (ex9) obj2;
                f = this.b ? 1.0f : 0.0f;
                ex9Var.r = f;
                ex9Var.E.setScaleX(hm.R1(0.8f, 1.0f, f));
                ex9Var.E.setScaleY(hm.R1(0.8f, 1.0f, ex9Var.r));
                ex9Var.E.setAlpha(ex9Var.r);
                ex9Var.s.invalidate();
                ex9Var.w.invalidate();
                Runnable runnable = (Runnable) obj;
                if (runnable != null) {
                    hm.c3(runnable);
                    break;
                }
                break;
            case 12:
                d1a d1aVar = (d1a) obj2;
                d1aVar.s = this.b ? 1.0f : 0.0f;
                d1aVar.b.invalidate();
                d1aVar.c.invalidate();
                d1aVar.e();
                TextView textView = d1aVar.E;
                if (textView != null) {
                    textView.setAlpha(d1aVar.s);
                }
                if (d1aVar.T) {
                    d1aVar.O.invalidate();
                }
                if (!d1aVar.T && (c1aVar = d1aVar.O) != null && c1aVar.getSeekBarWaveform() != null) {
                    q1a seekBarWaveform = d1aVar.O.getSeekBarWaveform();
                    seekBarWaveform.L = d1aVar.s;
                    bd2 bd2Var2 = seekBarWaveform.n;
                    if (bd2Var2 != null) {
                        bd2Var2.invalidate();
                    }
                }
                y0a y0aVar = (y0a) obj;
                if (y0aVar != null) {
                    y0aVar.run();
                    break;
                }
                break;
            case 13:
                ibb ibbVar = (ibb) obj2;
                u1 u1Var = ibbVar.c;
                f = this.b ? 1.0f : 0.0f;
                ibbVar.E = f;
                u1Var.setAlpha(f);
                u1Var.setScaleX(hm.R1(0.9f, 1.0f, ibbVar.E));
                u1Var.setScaleY(hm.R1(0.9f, 1.0f, ibbVar.E));
                ibbVar.b.invalidate();
                cbb cbbVar = (cbb) obj;
                if (cbbVar != null) {
                    hm.c3(cbbVar);
                    break;
                }
                break;
            case 14:
                ((seb) obj2).n0();
                if (!this.b) {
                    ((View) obj).setVisibility(8);
                    break;
                }
                break;
            default:
                lwb lwbVar = (lwb) obj2;
                lwbVar.y = this.b ? 1.0f : 0.0f;
                lwbVar.b.invalidate();
                lwbVar.c.invalidate();
                lwbVar.e();
                z58 z58Var = (z58) obj;
                if (z58Var != null) {
                    z58Var.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qx(FrameLayout frameLayout, Runnable runnable, byte b) {
        this.a = b;
        this.d = frameLayout;
        this.c = runnable;
    }

    public /* synthetic */ qx(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = obj2;
    }
}
