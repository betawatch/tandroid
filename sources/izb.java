// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class izb {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ jzb f;

    public izb(jzb jzbVar) {
        this.f = jzbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(am.M(2.0f));
    }

    public final void a(Canvas canvas, float f) {
        float f2;
        float f3;
        float f4;
        StaticLayout noThemeStaticLayout;
        float f5;
        float f6;
        float f7;
        byte b;
        jzb jzbVar = this.f;
        ImageReceiver imageReceiver = jzbVar.Q;
        float f8 = jzbVar.e;
        b97 b97Var = jzbVar.T;
        b97 b97Var2 = jzbVar.S;
        float f9 = jzbVar.d;
        float f10 = jzbVar.c;
        byte b2 = jzbVar.L;
        RectF rectF = jzbVar.w;
        if (jzbVar.a0 || jzbVar.E != null) {
            lg2 lg2Var = jzbVar.H;
            f2 = 255.0f;
            int w0 = jzbVar.H.a.l() ? jwb.w0(jwb.Di, jzbVar.y) : ((o14) lg2Var.a.f.get(lg2Var.c)).j;
            Paint paint = this.a;
            paint.setColor(w0);
            paint.setAlpha((int) (jzbVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float A = ah4.A(1.0f, jzbVar.N, am.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(A, A, jzbVar.getWidth() - A, jzbVar.getHeight() - A);
            float f11 = jzbVar.a;
            canvas.drawRoundRect(rectF, f11, f11, paint);
        } else {
            f4 = 0.5f;
            f2 = 255.0f;
            f3 = 4.0f;
        }
        int i = (int) (f * f2);
        Paint paint2 = this.b;
        paint2.setAlpha(i);
        Paint paint3 = this.c;
        paint3.setAlpha(i);
        rectF.set(f10, f10, jzbVar.getWidth() - f10, jzbVar.getHeight() - f10);
        p14 p14Var = jzbVar.H.a;
        if (p14Var != null) {
            if (!p14Var.l()) {
                if (b2 != 4) {
                    if (b2 == 2) {
                        jzbVar.H.getClass();
                        return;
                    }
                    float M = am.M(8.0f) + f10;
                    float M2 = am.M(b2 == 3 ? 5.0f : 22.0f) + f10;
                    if (b2 == 0 || b2 == 3) {
                        f5 = f8;
                        rectF.set(M2, M, ((b2 == 3 ? 1.2f : 1.0f) * f5) + M2, M + f9);
                    } else {
                        M = 0.12f * jzbVar.getMeasuredHeight();
                        f5 = f8;
                        rectF.set(jzbVar.getMeasuredWidth() - (jzbVar.getMeasuredWidth() * 0.65f), M, jzbVar.getMeasuredWidth() - (jzbVar.getMeasuredWidth() * 0.1f), jzbVar.getMeasuredHeight() * 0.32f);
                    }
                    if (b2 == 3) {
                        paint2 = paint3;
                    }
                    if (b2 == 0 || b2 == 3) {
                        f6 = f9;
                        f7 = 2.0f;
                        canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint2);
                    } else {
                        f7 = 2.0f;
                        f6 = f9;
                        b97Var2.setBounds((int) rectF.left, ((int) rectF.top) - am.M(2.0f), am.M(f3) + ((int) rectF.right), am.M(2.0f) + ((int) rectF.bottom));
                        b97Var2.Q = (int) (rectF.height() * f4);
                        b97Var2.c(canvas, paint2);
                    }
                    if (b2 == 0 || b2 == 3) {
                        float M3 = f10 + am.M(5.0f);
                        float M4 = f6 + am.M(f3) + M;
                        b = 3;
                        rectF.set(M3, M4, (f5 * (b2 == 3 ? 0.8f : 1.0f)) + M3, M4 + f6);
                    } else {
                        rectF.set(jzbVar.getMeasuredWidth() * 0.1f, jzbVar.getMeasuredHeight() * 0.35f, jzbVar.getMeasuredWidth() * 0.65f, jzbVar.getMeasuredHeight() * 0.55f);
                        b = 3;
                    }
                    if (b2 != 0 && b2 != b) {
                        b97Var.setBounds(((int) rectF.left) - am.M(f3), ((int) rectF.top) - am.M(f7), (int) rectF.right, am.M(f7) + ((int) rectF.bottom));
                        b97Var.Q = (int) (rectF.height() * f4);
                        b97Var.c(canvas, paint3);
                        return;
                    }
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                    if (jzbVar.V != 0) {
                        float centerY = rectF.centerY();
                        float height = (rectF.height() / f7) + rectF.left;
                        float height2 = rectF.right - (rectF.height() / f7);
                        rectF.set(height - am.M(8.0f), centerY - am.M(8.0f), height + am.M(8.0f), am.M(8.0f) + centerY);
                        imageReceiver.k0(rectF);
                        imageReceiver.h(canvas, null);
                        Drawable drawable = this.e;
                        if (drawable == null) {
                            drawable = jzbVar.getContext().getDrawable(R.drawable.mini_replace_16).mutate();
                            this.e = drawable;
                        }
                        int i2 = (int) height2;
                        int i3 = (int) centerY;
                        drawable.setBounds(i2 - am.M(8.0f), i3 - am.M(8.0f), am.M(8.0f) + i2, am.M(8.0f) + i3);
                        this.e.draw(canvas);
                        return;
                    }
                    return;
                }
                return;
            }
            jzbVar.H.a.getClass();
        }
        if (jzbVar.U == null) {
            float f12 = jzbVar.b;
            canvas.drawRoundRect(rectF, f12, f12, jzbVar.s);
            canvas.save();
            noThemeStaticLayout = jzbVar.getNoThemeStaticLayout();
            canvas.translate((jzbVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, am.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        p14 p14Var;
        Path path;
        int[] iArr;
        int i;
        jzb jzbVar = this.f;
        float f2 = jzbVar.b;
        Paint paint = jzbVar.r;
        if (this.d == null) {
            lg2 lg2Var = jzbVar.H;
            if (lg2Var == null || (p14Var = lg2Var.a) == null || !p14Var.l() || jzbVar.O == null) {
                canvas.drawRoundRect(jzbVar.w, f2, f2, jzbVar.s);
                return;
            }
            return;
        }
        canvas.save();
        path = jzbVar.x;
        canvas.clipPath(path);
        Drawable drawable = this.d;
        if (drawable instanceof BitmapDrawable) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = this.d.getIntrinsicHeight();
            if (intrinsicWidth / intrinsicHeight > jzbVar.getWidth() / jzbVar.getHeight()) {
                int width = (int) ((jzbVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                int width2 = (width - jzbVar.getWidth()) / 2;
                this.d.setBounds(width2, 0, width + width2, jzbVar.getHeight());
            } else {
                int height = (int) ((jzbVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                int height2 = (jzbVar.getHeight() - height) / 2;
                this.d.setBounds(0, height2, jzbVar.getWidth(), height + height2);
            }
        } else {
            drawable.setBounds(0, 0, jzbVar.getWidth(), jzbVar.getHeight());
        }
        this.d.setAlpha((int) (255.0f * f));
        this.d.draw(canvas);
        Drawable drawable2 = this.d;
        if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof xm7) && (i = (iArr = ((xm7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * f));
            float f3 = jzbVar.c;
            RectF rectF = am.P;
            rectF.set(f3, f3, jzbVar.getWidth() - f3, jzbVar.getHeight() - f3);
            canvas.drawRoundRect(rectF, f2, f2, paint);
            paint.setAlpha(alpha);
        }
        canvas.restore();
    }
}
