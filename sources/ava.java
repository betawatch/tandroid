// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ava extends View implements qb4 {
    public final /* synthetic */ byte a = 1;
    public Object b;
    public Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ava(Context context, cyb cybVar) {
        super(context);
        this.h = cybVar;
        this.b = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{-1135603, -404714}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.c = new Matrix();
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new xub(ki6.M0(2131744596, null), 14.16f, bm.o());
    }

    public static void a(Canvas canvas, Drawable drawable, float f, float f2, float f3, float f4) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            intrinsicWidth = bm.M(24.0f);
            intrinsicHeight = intrinsicWidth;
        }
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.setAlpha((int) (255.0f * f3));
        canvas.save();
        canvas.rotate(f4, f, f2);
        float U1 = bm.U1(0.6f, 1.0f, f3);
        canvas.scale(U1, U1, f, f2);
        ss9.m(intrinsicHeight, 2.0f, f2, f - (intrinsicWidth / 2.0f), canvas);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // qb4
    public final void E(float f, int i) {
        if (i == 1 && f == 1.0f) {
            this.c = null;
        }
    }

    public final void b(boolean z, boolean z2) {
        on0 on0Var = (on0) this.e;
        Drawable drawable = (Drawable) this.b;
        if (drawable == null) {
            if (z) {
                on0Var.a(true, false);
            }
        } else if (drawable instanceof pe0) {
            ((pe0) drawable).c(z2, z ? 1.0f : 0.0f);
        } else {
            on0Var.a(z, z2);
        }
    }

    public final void c(Drawable drawable) {
        rb4 rb4Var = (rb4) this.f;
        rb4Var.b();
        rb4Var.c(1.0f);
        this.c = null;
        Drawable drawable2 = (Drawable) this.b;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.b = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (!((eva) this.h).O) {
                ((on0) this.e).a(false, false);
            }
        }
        d();
        invalidate();
    }

    public final void d() {
        eva evaVar = (eva) this.h;
        setBackground(gyb.c0(evaVar.t0, 1, -1));
        Drawable drawable = (Drawable) this.b;
        if (drawable instanceof pe0) {
            ((pe0) drawable).a(evaVar.r0);
            ((pe0) ((Drawable) this.b)).b(evaVar.s0);
        } else if (drawable instanceof p87) {
            ((p87) drawable).j = evaVar.r0;
        } else if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(evaVar.r0, PorterDuff.Mode.SRC_IN));
        }
        ((Drawable) this.d).setColorFilter(new PorterDuffColorFilter(evaVar.s0, PorterDuff.Mode.SRC_IN));
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Matrix matrix = (Matrix) this.c;
                matrix.reset();
                matrix.postTranslate(bm.M(14.0f), 0.0f);
                matrix.postScale((getWidth() - bm.M(28.0f)) / 255.0f, 1.0f);
                LinearGradient linearGradient = (LinearGradient) this.b;
                linearGradient.setLocalMatrix(matrix);
                Paint paint = (Paint) this.d;
                paint.setShader(linearGradient);
                Object obj = this.f;
                xub xubVar = (xub) obj;
                float M = xubVar.c + bm.M(30.0f);
                Paint paint2 = (Paint) this.e;
                paint2.setColor(gyb.u0(gyb.X6, (cyb) this.h));
                canvas.drawRect(bm.M(24.0f), (getHeight() / 2.0f) - 1.0f, ((getWidth() - M) / 2.0f) - bm.M(8.0f), getHeight() / 2.0f, paint2);
                canvas.drawRect(bm.M(8.0f) + ((getWidth() + M) / 2.0f), (getHeight() / 2.0f) - 1.0f, getWidth() - bm.M(24.0f), getHeight() / 2.0f, paint2);
                RectF rectF = bm.P;
                rectF.set((getWidth() - M) / 2.0f, 0.0f, (getWidth() + M) / 2.0f, getHeight());
                canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, paint);
                ((xub) obj).c((getWidth() - xubVar.c) / 2.0f, getHeight() / 2.0f, 1.0f, -1, canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        switch (this.a) {
            case 0:
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                float f = ((on0) this.e).e;
                float f2 = ((rb4) this.f).f;
                Drawable drawable = (Drawable) this.c;
                if (drawable == null || f2 >= 0.5f) {
                    Drawable drawable2 = (Drawable) this.b;
                    if (drawable2 == null || f >= 1.0f) {
                        canvas2 = canvas;
                    } else {
                        float f3 = (f2 - 0.5f) * 2.0f;
                        canvas2 = canvas;
                        a(canvas2, drawable2, width, height, Math.min(1.0f, f3 + (drawable == null ? 1.0f : 0.0f)) * (1.0f - f), (-90.0f) * f);
                    }
                } else {
                    float z = n4c.z(f2, 2.0f, 1.0f, 1.0f - f);
                    canvas2 = canvas;
                    a(canvas2, drawable, width, height, z, 0.0f);
                }
                if (f > 0.0f) {
                    a(canvas2, (Drawable) this.d, width, height, f, (1.0f - f) * 90.0f);
                    break;
                }
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 0:
                super.setAlpha(f);
                ((eva) this.h).invalidate();
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        switch (this.a) {
            case 0:
                super.setTranslationX(f);
                ((eva) this.h).invalidate();
                break;
            default:
                super.setTranslationX(f);
                break;
        }
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                return drawable == ((Drawable) this.b) || drawable == ((Drawable) this.c) || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ava(eva evaVar, Context context) {
        super(context);
        this.h = evaVar;
        f73 f73Var = f73.h;
        this.e = new on0(0, this, f73Var, 380L, false);
        this.f = new rb4(1, this, f73Var, 380L, 1.0f);
        this.d = context.getDrawable(R.drawable.ic_ab_close).mutate();
        d();
    }
}
