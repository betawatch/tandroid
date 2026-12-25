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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class iac {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ jac f;

    public iac(jac jacVar) {
        this.f = jacVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(2.0f));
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
        jac jacVar = this.f;
        ImageReceiver imageReceiver = jacVar.T;
        float f8 = jacVar.e;
        qg7 qg7Var = jacVar.W;
        qg7 qg7Var2 = jacVar.V;
        float f9 = jacVar.d;
        float f10 = jacVar.c;
        byte b2 = jacVar.O;
        RectF rectF = jacVar.w;
        if (jacVar.d0 || jacVar.H != null) {
            zi2 zi2Var = jacVar.K;
            f2 = 255.0f;
            int u0 = jacVar.K.a.m() ? d7c.u0(d7c.xi, jacVar.y) : ((e64) zi2Var.a.f.get(zi2Var.c)).j;
            Paint paint = this.a;
            paint.setColor(u0);
            paint.setAlpha((int) (jacVar.Q * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float z = pl4.z(1.0f, jacVar.Q, cn.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(z, z, jacVar.getWidth() - z, jacVar.getHeight() - z);
            float f11 = jacVar.a;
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
        rectF.set(f10, f10, jacVar.getWidth() - f10, jacVar.getHeight() - f10);
        f64 f64Var = jacVar.K.a;
        if (f64Var != null) {
            if (!f64Var.m()) {
                if (b2 != 4) {
                    if (b2 == 2) {
                        jacVar.K.getClass();
                        return;
                    }
                    float M = cn.M(8.0f) + f10;
                    float M2 = cn.M(b2 == 3 ? 5.0f : 22.0f) + f10;
                    if (b2 == 0 || b2 == 3) {
                        f5 = f8;
                        rectF.set(M2, M, ((b2 == 3 ? 1.2f : 1.0f) * f5) + M2, M + f9);
                    } else {
                        M = 0.12f * jacVar.getMeasuredHeight();
                        f5 = f8;
                        rectF.set(jacVar.getMeasuredWidth() - (jacVar.getMeasuredWidth() * 0.65f), M, jacVar.getMeasuredWidth() - (jacVar.getMeasuredWidth() * 0.1f), jacVar.getMeasuredHeight() * 0.32f);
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
                        qg7Var2.setBounds((int) rectF.left, ((int) rectF.top) - cn.M(2.0f), cn.M(f3) + ((int) rectF.right), cn.M(2.0f) + ((int) rectF.bottom));
                        qg7Var2.Q = (int) (rectF.height() * f4);
                        qg7Var2.c(canvas, paint2);
                    }
                    if (b2 == 0 || b2 == 3) {
                        float M3 = f10 + cn.M(5.0f);
                        float M4 = f6 + cn.M(f3) + M;
                        b = 3;
                        rectF.set(M3, M4, (f5 * (b2 == 3 ? 0.8f : 1.0f)) + M3, M4 + f6);
                    } else {
                        rectF.set(jacVar.getMeasuredWidth() * 0.1f, jacVar.getMeasuredHeight() * 0.35f, jacVar.getMeasuredWidth() * 0.65f, jacVar.getMeasuredHeight() * 0.55f);
                        b = 3;
                    }
                    if (b2 != 0 && b2 != b) {
                        qg7Var.setBounds(((int) rectF.left) - cn.M(f3), ((int) rectF.top) - cn.M(f7), (int) rectF.right, cn.M(f7) + ((int) rectF.bottom));
                        qg7Var.Q = (int) (rectF.height() * f4);
                        qg7Var.c(canvas, paint3);
                        return;
                    }
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                    if (jacVar.b0 != 0) {
                        float centerY = rectF.centerY();
                        float height = (rectF.height() / f7) + rectF.left;
                        float height2 = rectF.right - (rectF.height() / f7);
                        rectF.set(height - cn.M(8.0f), centerY - cn.M(8.0f), height + cn.M(8.0f), cn.M(8.0f) + centerY);
                        imageReceiver.j0(rectF);
                        imageReceiver.g(canvas);
                        Drawable drawable = this.e;
                        if (drawable == null) {
                            drawable = jacVar.getContext().getDrawable(R.drawable.mini_replace_16).mutate();
                            this.e = drawable;
                        }
                        int i2 = (int) height2;
                        int i3 = (int) centerY;
                        drawable.setBounds(i2 - cn.M(8.0f), i3 - cn.M(8.0f), cn.M(8.0f) + i2, cn.M(8.0f) + i3);
                        this.e.draw(canvas);
                        return;
                    }
                    return;
                }
                return;
            }
            jacVar.K.a.getClass();
        }
        if (jacVar.a0 == null) {
            float f12 = jacVar.b;
            canvas.drawRoundRect(rectF, f12, f12, jacVar.s);
            canvas.save();
            noThemeStaticLayout = jacVar.getNoThemeStaticLayout();
            canvas.translate((jacVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, cn.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        f64 f64Var;
        Path path;
        int[] iArr;
        int i;
        jac jacVar = this.f;
        float f2 = jacVar.b;
        Paint paint = jacVar.r;
        if (this.d == null) {
            zi2 zi2Var = jacVar.K;
            if (zi2Var == null || (f64Var = zi2Var.a) == null || !f64Var.m() || jacVar.R == null) {
                canvas.drawRoundRect(jacVar.w, f2, f2, jacVar.s);
                return;
            }
            return;
        }
        canvas.save();
        path = jacVar.x;
        canvas.clipPath(path);
        Drawable drawable = this.d;
        if (drawable instanceof BitmapDrawable) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = this.d.getIntrinsicHeight();
            if (intrinsicWidth / intrinsicHeight > jacVar.getWidth() / jacVar.getHeight()) {
                int width = (int) ((jacVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                int width2 = (width - jacVar.getWidth()) / 2;
                this.d.setBounds(width2, 0, width + width2, jacVar.getHeight());
            } else {
                int height = (int) ((jacVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                int height2 = (jacVar.getHeight() - height) / 2;
                this.d.setBounds(0, height2, jacVar.getWidth(), height + height2);
            }
        } else {
            drawable.setBounds(0, 0, jacVar.getWidth(), jacVar.getHeight());
        }
        this.d.setAlpha((int) (255.0f * f));
        this.d.draw(canvas);
        Drawable drawable2 = this.d;
        if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof pu7) && (i = (iArr = ((pu7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * f));
            float f3 = jacVar.c;
            RectF rectF = cn.P;
            rectF.set(f3, f3, jacVar.getWidth() - f3, jacVar.getHeight() - f3);
            canvas.drawRoundRect(rectF, f2, f2, paint);
            paint.setAlpha(alpha);
        }
        canvas.restore();
    }
}
