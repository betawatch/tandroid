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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class p9c {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ q9c f;

    public p9c(q9c q9cVar) {
        this.f = q9cVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.M(2.0f));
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
        q9c q9cVar = this.f;
        ImageReceiver imageReceiver = q9cVar.T;
        float f8 = q9cVar.e;
        sf7 sf7Var = q9cVar.W;
        sf7 sf7Var2 = q9cVar.V;
        float f9 = q9cVar.d;
        float f10 = q9cVar.c;
        byte b2 = q9cVar.O;
        RectF rectF = q9cVar.w;
        if (q9cVar.d0 || q9cVar.H != null) {
            xh2 xh2Var = q9cVar.K;
            f2 = 255.0f;
            int u0 = q9cVar.K.a.l() ? j6c.u0(j6c.xi, q9cVar.y) : ((z44) xh2Var.a.f.get(xh2Var.c)).j;
            Paint paint = this.a;
            paint.setColor(u0);
            paint.setAlpha((int) (q9cVar.Q * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float z = nk4.z(1.0f, q9cVar.Q, cm.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(z, z, q9cVar.getWidth() - z, q9cVar.getHeight() - z);
            float f11 = q9cVar.a;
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
        rectF.set(f10, f10, q9cVar.getWidth() - f10, q9cVar.getHeight() - f10);
        a54 a54Var = q9cVar.K.a;
        if (a54Var != null) {
            if (!a54Var.l()) {
                if (b2 != 4) {
                    if (b2 == 2) {
                        q9cVar.K.getClass();
                        return;
                    }
                    float M = cm.M(8.0f) + f10;
                    float M2 = cm.M(b2 == 3 ? 5.0f : 22.0f) + f10;
                    if (b2 == 0 || b2 == 3) {
                        f5 = f8;
                        rectF.set(M2, M, ((b2 == 3 ? 1.2f : 1.0f) * f5) + M2, M + f9);
                    } else {
                        M = 0.12f * q9cVar.getMeasuredHeight();
                        f5 = f8;
                        rectF.set(q9cVar.getMeasuredWidth() - (q9cVar.getMeasuredWidth() * 0.65f), M, q9cVar.getMeasuredWidth() - (q9cVar.getMeasuredWidth() * 0.1f), q9cVar.getMeasuredHeight() * 0.32f);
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
                        sf7Var2.setBounds((int) rectF.left, ((int) rectF.top) - cm.M(2.0f), cm.M(f3) + ((int) rectF.right), cm.M(2.0f) + ((int) rectF.bottom));
                        sf7Var2.Q = (int) (rectF.height() * f4);
                        sf7Var2.c(canvas, paint2);
                    }
                    if (b2 == 0 || b2 == 3) {
                        float M3 = f10 + cm.M(5.0f);
                        float M4 = f6 + cm.M(f3) + M;
                        b = 3;
                        rectF.set(M3, M4, (f5 * (b2 == 3 ? 0.8f : 1.0f)) + M3, M4 + f6);
                    } else {
                        rectF.set(q9cVar.getMeasuredWidth() * 0.1f, q9cVar.getMeasuredHeight() * 0.35f, q9cVar.getMeasuredWidth() * 0.65f, q9cVar.getMeasuredHeight() * 0.55f);
                        b = 3;
                    }
                    if (b2 != 0 && b2 != b) {
                        sf7Var.setBounds(((int) rectF.left) - cm.M(f3), ((int) rectF.top) - cm.M(f7), (int) rectF.right, cm.M(f7) + ((int) rectF.bottom));
                        sf7Var.Q = (int) (rectF.height() * f4);
                        sf7Var.c(canvas, paint3);
                        return;
                    }
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                    if (q9cVar.b0 != 0) {
                        float centerY = rectF.centerY();
                        float height = (rectF.height() / f7) + rectF.left;
                        float height2 = rectF.right - (rectF.height() / f7);
                        rectF.set(height - cm.M(8.0f), centerY - cm.M(8.0f), height + cm.M(8.0f), cm.M(8.0f) + centerY);
                        imageReceiver.j0(rectF);
                        imageReceiver.g(canvas);
                        Drawable drawable = this.e;
                        if (drawable == null) {
                            drawable = q9cVar.getContext().getDrawable(R.drawable.mini_replace_16).mutate();
                            this.e = drawable;
                        }
                        int i2 = (int) height2;
                        int i3 = (int) centerY;
                        drawable.setBounds(i2 - cm.M(8.0f), i3 - cm.M(8.0f), cm.M(8.0f) + i2, cm.M(8.0f) + i3);
                        this.e.draw(canvas);
                        return;
                    }
                    return;
                }
                return;
            }
            q9cVar.K.a.getClass();
        }
        if (q9cVar.a0 == null) {
            float f12 = q9cVar.b;
            canvas.drawRoundRect(rectF, f12, f12, q9cVar.s);
            canvas.save();
            noThemeStaticLayout = q9cVar.getNoThemeStaticLayout();
            canvas.translate((q9cVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, cm.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        a54 a54Var;
        Path path;
        int[] iArr;
        int i;
        q9c q9cVar = this.f;
        float f2 = q9cVar.b;
        Paint paint = q9cVar.r;
        if (this.d == null) {
            xh2 xh2Var = q9cVar.K;
            if (xh2Var == null || (a54Var = xh2Var.a) == null || !a54Var.l() || q9cVar.R == null) {
                canvas.drawRoundRect(q9cVar.w, f2, f2, q9cVar.s);
                return;
            }
            return;
        }
        canvas.save();
        path = q9cVar.x;
        canvas.clipPath(path);
        Drawable drawable = this.d;
        if (drawable instanceof BitmapDrawable) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = this.d.getIntrinsicHeight();
            if (intrinsicWidth / intrinsicHeight > q9cVar.getWidth() / q9cVar.getHeight()) {
                int width = (int) ((q9cVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                int width2 = (width - q9cVar.getWidth()) / 2;
                this.d.setBounds(width2, 0, width + width2, q9cVar.getHeight());
            } else {
                int height = (int) ((q9cVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                int height2 = (q9cVar.getHeight() - height) / 2;
                this.d.setBounds(0, height2, q9cVar.getWidth(), height + height2);
            }
        } else {
            drawable.setBounds(0, 0, q9cVar.getWidth(), q9cVar.getHeight());
        }
        this.d.setAlpha((int) (255.0f * f));
        this.d.draw(canvas);
        Drawable drawable2 = this.d;
        if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof rt7) && (i = (iArr = ((rt7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * f));
            float f3 = q9cVar.c;
            RectF rectF = cm.P;
            rectF.set(f3, f3, q9cVar.getWidth() - f3, q9cVar.getHeight() - f3);
            canvas.drawRoundRect(rectF, f2, f2, paint);
            paint.setAlpha(alpha);
        }
        canvas.restore();
    }
}
