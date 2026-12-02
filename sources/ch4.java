// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ch4(hx5 hx5Var, RectF rectF) {
        this.a = (byte) 18;
        this.b = hx5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fh4 fh4Var = (fh4) obj;
                fh4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fh4Var.invalidate();
                break;
            case 1:
                ((fi4) obj).f(valueAnimator);
                break;
            case 2:
                fi4 fi4Var = ((xh4) obj).F;
                fi4Var.G.invalidate();
                fi4Var.invalidate();
                break;
            case 3:
                ej4 ej4Var = (ej4) obj;
                ej4Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = ej4Var.c;
                imageView.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                imageView.setScaleX(f);
                imageView.setScaleY(f);
                View view = ej4Var.f;
                float f2 = 1.0f - floatValue;
                view.setAlpha(f2);
                float f3 = (f2 * 0.5f) + 0.5f;
                view.setScaleX(f3);
                view.setScaleY(f3);
                break;
            case 4:
                pm4 pm4Var = (pm4) obj;
                pm4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pm4Var.i();
                break;
            case 5:
                qm4 qm4Var = (qm4) obj;
                qm4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qm4Var.invalidate();
                break;
            case 6:
                ((wn4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 7:
                ((gw4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 8:
                jc5 jc5Var = (jc5) obj;
                jc5Var.K2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jc5Var.E1(true);
                jc5Var.k1.invalidate();
                jc5Var.F1.invalidate();
                break;
            case 9:
                wb5 wb5Var = (wb5) obj;
                wb5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wb5Var.a.invalidate();
                break;
            case 10:
                zb5 zb5Var = (zb5) obj;
                zb5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jc5 jc5Var2 = zb5Var.L;
                jc5Var2.F1.invalidate();
                jc5Var2.P3.invalidate();
                jc5Var2.b.invalidate();
                jc5Var2.A1();
                break;
            case 11:
                rd5 rd5Var = (rd5) obj;
                pd5 pd5Var = rd5Var.a;
                if (!rd5Var.H) {
                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    rd5Var.d0 = floatValue2;
                    rd5Var.W.setPinnedProgress(floatValue2);
                    pd5Var.setScaleX(1.0f - (rd5Var.d0 * 0.6f));
                    pd5Var.setScaleY(1.0f - (rd5Var.d0 * 0.6f));
                    if (rd5Var.Y) {
                        rd5Var.j();
                        break;
                    }
                }
                break;
            case 12:
                zd5 zd5Var = (zd5) obj;
                zd5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zd5Var.d();
                break;
            case 13:
                ag5 ag5Var = (ag5) obj;
                ne0 ne0Var = ag5Var.a;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f4 = ag5Var.I ? 1.0f - (0.18f * floatValue3) : 0.82f + (0.18f * floatValue3);
                ne0Var.setScaleX(f4);
                ne0Var.setScaleY(f4);
                if (!ag5Var.I) {
                    floatValue3 = 1.0f - floatValue3;
                }
                ag5Var.J = floatValue3;
                ag5Var.invalidate();
                break;
            case 14:
                kj5 kj5Var = (kj5) obj;
                kj5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                kj5Var.invalidate();
                break;
            case 15:
                zq5 zq5Var = (zq5) obj;
                zq5Var.getClass();
                zq5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 16:
                mw5 mw5Var = (mw5) obj;
                mw5Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mw5Var.b.invalidate();
                break;
            case 17:
                mw5 mw5Var2 = ((lw5) obj).e;
                mw5Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                mw5Var2.b.invalidate();
                break;
            case 18:
                hx5 hx5Var = (hx5) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dx5 dx5Var = hx5Var.C;
                if (dx5Var != null) {
                    dx5Var.setProgress(floatValue4);
                }
                hx5Var.y(floatValue4);
                break;
            case 19:
                ((dx5) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 20:
                pz5 pz5Var = (pz5) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pz5Var.s = floatValue5;
                pz5Var.d(floatValue5);
                break;
            case 21:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i = LimitPreviewView.p0;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                limitPreviewView.c0 = floatValue6 < 0.5f ? (floatValue6 / 0.5f) * (-7.0f) : (1.0f - ((floatValue6 - 0.5f) / 0.5f)) * (-7.0f);
                break;
            case 22:
                zb6 zb6Var = (zb6) obj;
                zb6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zb6Var.invalidateSelf();
                break;
            case 23:
                l98 l98Var = (l98) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l98Var.c.setAlpha(floatValue7);
                l98Var.a.setAlpha(gl.S1(0.0f, 0.5f, floatValue7));
                l98Var.invalidate();
                break;
            case 24:
                ((uc6) obj).invalidate();
                break;
            case 25:
                nc6 nc6Var = (nc6) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = nc6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (gl.S1(nc6Var.f, 1.0f, floatValue8) * 255.0f));
                    nc6Var.h.invalidate();
                    break;
                }
                break;
            case 26:
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nc6 nc6Var2 = (nc6) ((fd5) obj).b;
                Drawable drawable2 = nc6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (gl.S1(1.0f, nc6Var2.f, floatValue9) * 255.0f));
                    nc6Var2.h.invalidate();
                    break;
                }
                break;
            case 27:
                ((ag6) obj).v0();
                break;
            case 28:
                ((tg8) obj).L.f0.invalidate();
                break;
            default:
                ((ym7) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ ch4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
