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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pja extends View implements s84 {
    public final /* synthetic */ byte a = 1;
    public Object b;
    public Object c;
    public final Object d;
    public Object e;
    public Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pja(Context context, ave aveVar) {
        super(context);
        this.h = aveVar;
        this.b = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{-1135603, -404714}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.c = new Matrix();
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new tre(md6.M0(2131744450, null), 14.16f, pm.o());
    }

    public static void a(Canvas canvas, Drawable drawable, float f, float f2, float f3, float f4) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            intrinsicWidth = pm.M(24.0f);
            intrinsicHeight = intrinsicWidth;
        }
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.setAlpha((int) (255.0f * f3));
        canvas.save();
        canvas.rotate(f4, f, f2);
        float V1 = pm.V1(0.6f, 1.0f, f3);
        canvas.scale(V1, V1, f, f2);
        dja.q(intrinsicHeight, 2.0f, f2, f - (intrinsicWidth / 2.0f), canvas);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        invalidate();
    }

    public final void b(boolean z, boolean z2) {
        wn0 wn0Var = (wn0) this.e;
        Drawable drawable = (Drawable) this.b;
        if (drawable == null) {
            if (z) {
                wn0Var.a(true, false);
            }
        } else if (drawable instanceof ye0) {
            ((ye0) drawable).c(z2, z ? 1.0f : 0.0f);
        } else {
            wn0Var.a(z, z2);
        }
    }

    public final void c(Drawable drawable) {
        t84 t84Var = (t84) this.f;
        t84Var.b();
        t84Var.c(1.0f);
        this.c = null;
        Drawable drawable2 = (Drawable) this.b;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.b = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (!((sja) this.h).R) {
                ((wn0) this.e).a(false, false);
            }
        }
        d();
        invalidate();
    }

    public final void d() {
        sja sjaVar = (sja) this.h;
        setBackground(eve.d0(sjaVar.w0, 1, -1));
        Drawable drawable = (Drawable) this.b;
        if (drawable instanceof ye0) {
            ((ye0) drawable).a(sjaVar.u0);
            ((ye0) ((Drawable) this.b)).b(sjaVar.v0);
        } else if (drawable instanceof h37) {
            ((h37) drawable).j = sjaVar.u0;
        } else if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(sjaVar.u0, PorterDuff.Mode.SRC_IN));
        }
        ((Drawable) this.d).setColorFilter(new PorterDuffColorFilter(sjaVar.v0, PorterDuff.Mode.SRC_IN));
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Matrix matrix = (Matrix) this.c;
                matrix.reset();
                matrix.postTranslate(pm.M(14.0f), 0.0f);
                matrix.postScale((getWidth() - pm.M(28.0f)) / 255.0f, 1.0f);
                LinearGradient linearGradient = (LinearGradient) this.b;
                linearGradient.setLocalMatrix(matrix);
                Paint paint = (Paint) this.d;
                paint.setShader(linearGradient);
                tre treVar = (tre) this.f;
                float M = treVar.c + pm.M(30.0f);
                Paint paint2 = (Paint) this.e;
                paint2.setColor(eve.u0(eve.X6, (ave) this.h));
                canvas.drawRect(pm.M(24.0f), (getHeight() / 2.0f) - 1.0f, ((getWidth() - M) / 2.0f) - pm.M(8.0f), getHeight() / 2.0f, paint2);
                canvas.drawRect(pm.M(8.0f) + ((getWidth() + M) / 2.0f), (getHeight() / 2.0f) - 1.0f, getWidth() - pm.M(24.0f), getHeight() / 2.0f, paint2);
                RectF rectF = pm.P;
                rectF.set((getWidth() - M) / 2.0f, 0.0f, (getWidth() + M) / 2.0f, getHeight());
                canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, paint);
                ((tre) this.f).c((getWidth() - treVar.c) / 2.0f, getHeight() / 2.0f, 1.0f, -1, canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // s84
    public final void f0(float f, int i) {
        if (i == 1 && f == 1.0f) {
            this.c = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int c;
        int[] iArr;
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                float f2 = ((wn0) this.e).e;
                float f3 = ((t84) this.f).f;
                Drawable drawable = (Drawable) this.c;
                if (drawable == null || f3 >= 0.5f) {
                    Drawable drawable2 = (Drawable) this.b;
                    if (drawable2 == null || f2 >= 1.0f) {
                        f = width;
                    } else {
                        f = width;
                        a(canvas, drawable2, f, height, Math.min(1.0f, ((f3 - 0.5f) * 2.0f) + (drawable == null ? 1.0f : 0.0f)) * (1.0f - f2), f2 * (-90.0f));
                    }
                } else {
                    f = width;
                    a(canvas, drawable, f, height, dja.A(f3, 2.0f, 1.0f, 1.0f - f2), 0.0f);
                }
                if (f2 > 0.0f) {
                    a(canvas, (Drawable) obj, f, height, f2, (1.0f - f2) * 90.0f);
                    break;
                }
                break;
            case 1:
            default:
                super.onDraw(canvas);
                break;
            case 2:
                Paint paint = (Paint) this.c;
                RectF rectF = (RectF) obj;
                Drawable drawable3 = (Drawable) this.b;
                e0g e0gVar = (e0g) this.h;
                if (((tre) this.e) != null) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    yzf yzfVar = e0gVar.H;
                    uzf uzfVar = yzfVar.b;
                    float[] fArr = (float[]) yzfVar.h.b;
                    if (uzfVar != null) {
                        int[][] iArr2 = uzfVar.H;
                        int[] iArr3 = iArr2[0];
                        c = iArr3 == null ? uzf.o0[3] : (fArr == null || (iArr = iArr2[1]) == null) ? iArr3[3] : im2.f(uzf.c(fArr[8]), iArr3[3], iArr[3]);
                    } else {
                        c = l1g.c(-16745754, fArr);
                    }
                    paint.setColor(im2.p(im2.f(0.28235292f, c, l1g.c(-16767562, e0gVar.f0)), jq7.t3));
                    canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, paint);
                    float height2 = getHeight() / 2.0f;
                    int M = pm.M(12.0f);
                    float M2 = pm.M(7.0f);
                    int i = (int) M2;
                    int i2 = (int) (height2 - (M / 2.0f));
                    drawable3.setBounds(i, i2, i + M, i2 + M);
                    drawable3.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                    drawable3.draw(canvas);
                    float M3 = pm.M(4.0f) + M + M2;
                    ((tre) this.e).c(M3, height2, 1.0f, -1, canvas);
                    if (((tre) this.f) != null) {
                        float M4 = ((tre) this.e).c + pm.M(4.0f) + M3;
                        tre treVar = (tre) this.f;
                        float[] fArr2 = e0gVar.f0;
                        treVar.c(M4, height2, 1.0f, im2.f(0.3f, fArr2 != null ? im2.f(fArr2[8], l1g.q(-7868417, 0, fArr2), l1g.q(-7868417, 3, fArr2)) : -7868417, -1), canvas);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 2:
                float M = pm.M(23.0f);
                tre treVar = (tre) this.e;
                float M2 = M + (treVar == null ? 0.0f : treVar.c) + pm.M(8.0f);
                if (((tre) this.f) != null) {
                    M2 += pm.M(4.0f) + ((tre) this.f).c;
                }
                setMeasuredDimension((int) Math.ceil(M2), pm.M(18.0f));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 0:
                super.setAlpha(f);
                ((sja) this.h).invalidate();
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
                ((sja) this.h).invalidate();
                break;
            default:
                super.setTranslationX(f);
                break;
        }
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
    public pja(e0g e0gVar, Context context) {
        super(context);
        this.h = e0gVar;
        this.c = new Paint(1);
        this.d = new RectF();
        this.b = b50.e(context, R.drawable.filled_gram_earnings);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pja(sja sjaVar, Context context) {
        super(context);
        this.h = sjaVar;
        q33 q33Var = q33.h;
        this.e = new wn0(0, this, q33Var, 380L, false);
        this.f = new t84(1, this, q33Var, 380L, 1.0f);
        this.d = context.getDrawable(R.drawable.ic_ab_close).mutate();
        d();
    }
}
