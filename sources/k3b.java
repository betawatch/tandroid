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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k3b extends View implements zf4 {
    public final /* synthetic */ byte a = 1;
    public Object b;
    public Object c;
    public final Object d;
    public Object e;
    public Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3b(Context context, bqd bqdVar) {
        super(context);
        this.h = bqdVar;
        this.b = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{-1135603, -404714}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.c = new Matrix();
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new vmd(oo6.M0(2131744489, null), 14.16f, an.o());
    }

    public static void a(Canvas canvas, Drawable drawable, float f, float f2, float f3, float f4) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            intrinsicWidth = an.M(24.0f);
            intrinsicHeight = intrinsicWidth;
        }
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.setAlpha((int) (255.0f * f3));
        canvas.save();
        canvas.rotate(f4, f, f2);
        float V1 = an.V1(0.6f, 1.0f, f3);
        canvas.scale(V1, V1, f, f2);
        dd9.m(intrinsicHeight, 2.0f, f2, f - (intrinsicWidth / 2.0f), canvas);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        invalidate();
    }

    public final void b(boolean z, boolean z2) {
        bp0 bp0Var = (bp0) this.e;
        Drawable drawable = (Drawable) this.b;
        if (drawable == null) {
            if (z) {
                bp0Var.a(true, false);
            }
        } else if (drawable instanceof yf0) {
            ((yf0) drawable).c(z2, z ? 1.0f : 0.0f);
        } else {
            bp0Var.a(z, z2);
        }
    }

    public final void c(Drawable drawable) {
        ag4 ag4Var = (ag4) this.f;
        ag4Var.b();
        ag4Var.c(1.0f);
        this.c = null;
        Drawable drawable2 = (Drawable) this.b;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.b = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (!((o3b) this.h).R) {
                ((bp0) this.e).a(false, false);
            }
        }
        d();
        invalidate();
    }

    public final void d() {
        o3b o3bVar = (o3b) this.h;
        setBackground(fqd.d0(o3bVar.w0, 1, -1));
        Drawable drawable = (Drawable) this.b;
        if (drawable instanceof yf0) {
            ((yf0) drawable).a(o3bVar.u0);
            ((yf0) ((Drawable) this.b)).b(o3bVar.v0);
        } else if (drawable instanceof ve7) {
            ((ve7) drawable).j = o3bVar.u0;
        } else if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(o3bVar.u0, PorterDuff.Mode.SRC_IN));
        }
        ((Drawable) this.d).setColorFilter(new PorterDuffColorFilter(o3bVar.v0, PorterDuff.Mode.SRC_IN));
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Matrix matrix = (Matrix) this.c;
                matrix.reset();
                matrix.postTranslate(an.M(14.0f), 0.0f);
                matrix.postScale((getWidth() - an.M(28.0f)) / 255.0f, 1.0f);
                LinearGradient linearGradient = (LinearGradient) this.b;
                linearGradient.setLocalMatrix(matrix);
                Paint paint = (Paint) this.d;
                paint.setShader(linearGradient);
                vmd vmdVar = (vmd) this.f;
                float M = vmdVar.c + an.M(30.0f);
                Paint paint2 = (Paint) this.e;
                paint2.setColor(fqd.u0(fqd.X6, (bqd) this.h));
                canvas.drawRect(an.M(24.0f), (getHeight() / 2.0f) - 1.0f, ((getWidth() - M) / 2.0f) - an.M(8.0f), getHeight() / 2.0f, paint2);
                canvas.drawRect(an.M(8.0f) + ((getWidth() + M) / 2.0f), (getHeight() / 2.0f) - 1.0f, getWidth() - an.M(24.0f), getHeight() / 2.0f, paint2);
                RectF rectF = an.P;
                rectF.set((getWidth() - M) / 2.0f, 0.0f, (getWidth() + M) / 2.0f, getHeight());
                canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, paint);
                ((vmd) this.f).c((getWidth() - vmdVar.c) / 2.0f, getHeight() / 2.0f, 1.0f, -1, canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // zf4
    public final void e0(float f, int i) {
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
                float f2 = ((bp0) this.e).e;
                float f3 = ((ag4) this.f).f;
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
                    a(canvas, drawable, f, height, uwb.B(f3, 2.0f, 1.0f, 1.0f - f2), 0.0f);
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
                nwe nweVar = (nwe) this.h;
                if (((vmd) this.e) != null) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    hwe hweVar = nweVar.H;
                    dwe dweVar = hweVar.b;
                    float[] fArr = (float[]) hweVar.h.b;
                    if (dweVar != null) {
                        int[][] iArr2 = dweVar.H;
                        int[] iArr3 = iArr2[0];
                        c = iArr3 == null ? dwe.o0[3] : (fArr == null || (iArr = iArr2[1]) == null) ? iArr3[3] : fr2.f(dwe.c(fArr[8]), iArr3[3], iArr[3]);
                    } else {
                        c = uxe.c(-16745754, fArr);
                    }
                    paint.setColor(fr2.p(fr2.f(0.28235292f, c, uxe.c(-16767562, nweVar.f0)), q28.t3));
                    canvas.drawRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, paint);
                    float height2 = getHeight() / 2.0f;
                    int M = an.M(12.0f);
                    float M2 = an.M(7.0f);
                    int i = (int) M2;
                    int i2 = (int) (height2 - (M / 2.0f));
                    drawable3.setBounds(i, i2, i + M, i2 + M);
                    drawable3.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                    drawable3.draw(canvas);
                    float M3 = an.M(4.0f) + M + M2;
                    ((vmd) this.e).c(M3, height2, 1.0f, -1, canvas);
                    if (((vmd) this.f) != null) {
                        float M4 = ((vmd) this.e).c + an.M(4.0f) + M3;
                        vmd vmdVar = (vmd) this.f;
                        float[] fArr2 = nweVar.f0;
                        vmdVar.c(M4, height2, 1.0f, fr2.f(0.3f, fArr2 != null ? fr2.f(fArr2[8], uxe.q(-7868417, 0, fArr2), uxe.q(-7868417, 3, fArr2)) : -7868417, -1), canvas);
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
                float M = an.M(23.0f);
                vmd vmdVar = (vmd) this.e;
                float M2 = M + (vmdVar == null ? 0.0f : vmdVar.c) + an.M(8.0f);
                if (((vmd) this.f) != null) {
                    M2 += an.M(4.0f) + ((vmd) this.f).c;
                }
                setMeasuredDimension((int) Math.ceil(M2), an.M(18.0f));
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
                ((o3b) this.h).invalidate();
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
                ((o3b) this.h).invalidate();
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
    public k3b(nwe nweVar, Context context) {
        super(context);
        this.h = nweVar;
        this.c = new Paint(1);
        this.d = new RectF();
        this.b = w50.e(context, R.drawable.filled_gram_earnings);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3b(o3b o3bVar, Context context) {
        super(context);
        this.h = o3bVar;
        c93 c93Var = c93.h;
        this.e = new bp0(0, this, c93Var, 380L, false);
        this.f = new ag4(1, this, c93Var, 380L, 1.0f);
        this.d = context.getDrawable(R.drawable.ic_ab_close).mutate();
        d();
    }
}
