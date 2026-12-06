// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dc4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dc4(sy5 sy5Var, RectF rectF) {
        this.a = (byte) 23;
        this.b = sy5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ec4 ec4Var = (ec4) obj;
                ec4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ec4Var.invalidate();
                break;
            case 1:
                bd4 bd4Var = (bd4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < bd4Var.getChildCount()) {
                    bd4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                break;
            case 2:
                bd4 bd4Var2 = (bd4) ((uc4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bd4Var2.I = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < bd4Var2.getChildCount()) {
                    bd4Var2.getChildAt(i).setAlpha(min);
                    bd4Var2.getChildAt(i).setTranslationY((1.0f - bd4Var2.I) * ul.M(6.0f));
                    i++;
                }
                bd4Var2.requestLayout();
                break;
            case 3:
                wc4 wc4Var = (wc4) obj;
                wc4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wc4Var.b();
                wc4Var.invalidate();
                break;
            case 4:
                pi4 pi4Var = (pi4) obj;
                pi4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pi4Var.invalidate();
                break;
            case 5:
                ((nj4) obj).f(valueAnimator);
                break;
            case 6:
                nj4 nj4Var = ((fj4) obj).F;
                nj4Var.G.invalidate();
                nj4Var.invalidate();
                break;
            case 7:
                lk4 lk4Var = (lk4) obj;
                lk4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = lk4Var.c;
                imageView.setAlpha(floatValue3);
                float f = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f);
                imageView.setScaleY(f);
                View view = lk4Var.f;
                float f2 = 1.0f - floatValue3;
                view.setAlpha(f2);
                float f3 = (f2 * 0.5f) + 0.5f;
                view.setScaleX(f3);
                view.setScaleY(f3);
                break;
            case 8:
                un4 un4Var = (un4) obj;
                un4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                un4Var.i();
                break;
            case 9:
                vn4 vn4Var = (vn4) obj;
                vn4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vn4Var.invalidate();
                break;
            case 10:
                ((ap4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                ((qx4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                td5 td5Var = (td5) obj;
                td5Var.K2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                td5Var.E1(true);
                td5Var.k1.invalidate();
                td5Var.F1.invalidate();
                break;
            case 13:
                gd5 gd5Var = (gd5) obj;
                gd5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gd5Var.a.invalidate();
                break;
            case 14:
                jd5 jd5Var = (jd5) obj;
                jd5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                td5 td5Var2 = jd5Var.L;
                td5Var2.F1.invalidate();
                td5Var2.P3.invalidate();
                td5Var2.b.invalidate();
                td5Var2.A1();
                break;
            case 15:
                af5 af5Var = (af5) obj;
                ye5 ye5Var = af5Var.a;
                if (!af5Var.H) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    af5Var.d0 = floatValue4;
                    af5Var.W.setPinnedProgress(floatValue4);
                    ye5Var.setScaleX(1.0f - (af5Var.d0 * 0.6f));
                    ye5Var.setScaleY(1.0f - (af5Var.d0 * 0.6f));
                    if (af5Var.Y) {
                        af5Var.j();
                        break;
                    }
                }
                break;
            case 16:
                if5 if5Var = (if5) obj;
                if5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if5Var.d();
                break;
            case 17:
                jh5 jh5Var = (jh5) obj;
                gf0 gf0Var = jh5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f4 = jh5Var.I ? 1.0f - (0.18f * floatValue5) : 0.82f + (0.18f * floatValue5);
                gf0Var.setScaleX(f4);
                gf0Var.setScaleY(f4);
                if (!jh5Var.I) {
                    floatValue5 = 1.0f - floatValue5;
                }
                jh5Var.J = floatValue5;
                jh5Var.invalidate();
                break;
            case 18:
                uk5 uk5Var = (uk5) obj;
                uk5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                uk5Var.invalidate();
                break;
            case 19:
                js5 js5Var = (js5) obj;
                js5Var.getClass();
                js5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 20:
                vx5 vx5Var = (vx5) obj;
                vx5Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vx5Var.b.invalidate();
                break;
            case 21:
                vx5 vx5Var2 = ((ux5) obj).e;
                vx5Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vx5Var2.b.invalidate();
                break;
            case 22:
                ((oy5) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 23:
                sy5 sy5Var = (sy5) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oy5 oy5Var = sy5Var.E;
                if (oy5Var != null) {
                    oy5Var.setProgress(floatValue6);
                }
                sy5Var.y(floatValue6);
                break;
            case 24:
                z06 z06Var = (z06) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z06Var.s = floatValue7;
                z06Var.d(floatValue7);
                break;
            case 25:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i2 = LimitPreviewView.p0;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                limitPreviewView.c0 = floatValue8 < 0.5f ? (floatValue8 / 0.5f) * (-7.0f) : (1.0f - ((floatValue8 - 0.5f) / 0.5f)) * (-7.0f);
                break;
            case 26:
                jd6 jd6Var = (jd6) obj;
                jd6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jd6Var.invalidateSelf();
                break;
            case 27:
                rb8 rb8Var = (rb8) obj;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rb8Var.c.setAlpha(floatValue9);
                rb8Var.a.setAlpha(ul.T1(0.0f, 0.5f, floatValue9));
                rb8Var.invalidate();
                break;
            case 28:
                ((fe6) obj).invalidate();
                break;
            default:
                yd6 yd6Var = (yd6) obj;
                float floatValue10 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = yd6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (ul.T1(yd6Var.f, 1.0f, floatValue10) * 255.0f));
                    yd6Var.h.invalidate();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dc4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
