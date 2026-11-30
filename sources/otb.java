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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class otb {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ ptb f;

    public otb(ptb ptbVar) {
        this.f = ptbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(2.0f));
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
        ptb ptbVar = this.f;
        ImageReceiver imageReceiver = ptbVar.Q;
        float f8 = ptbVar.e;
        y47 y47Var = ptbVar.T;
        y47 y47Var2 = ptbVar.S;
        float f9 = ptbVar.d;
        float f10 = ptbVar.c;
        byte b2 = ptbVar.L;
        RectF rectF = ptbVar.w;
        if (ptbVar.a0 || ptbVar.E != null) {
            we2 we2Var = ptbVar.H;
            f2 = 255.0f;
            int v0 = ptbVar.H.a.l() ? pqb.v0(pqb.Fi, ptbVar.y) : ((mz3) we2Var.a.f.get(we2Var.c)).j;
            Paint paint = this.a;
            paint.setColor(v0);
            paint.setAlpha((int) (ptbVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float A = me4.A(1.0f, ptbVar.N, gl.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(A, A, ptbVar.getWidth() - A, ptbVar.getHeight() - A);
            float f11 = ptbVar.a;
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
        rectF.set(f10, f10, ptbVar.getWidth() - f10, ptbVar.getHeight() - f10);
        nz3 nz3Var = ptbVar.H.a;
        if (nz3Var != null) {
            if (!nz3Var.l()) {
                if (b2 != 4) {
                    if (b2 == 2) {
                        ptbVar.H.getClass();
                        return;
                    }
                    float M = gl.M(8.0f) + f10;
                    float M2 = gl.M(b2 == 3 ? 5.0f : 22.0f) + f10;
                    if (b2 == 0 || b2 == 3) {
                        f5 = f8;
                        rectF.set(M2, M, ((b2 == 3 ? 1.2f : 1.0f) * f5) + M2, M + f9);
                    } else {
                        M = 0.12f * ptbVar.getMeasuredHeight();
                        f5 = f8;
                        rectF.set(ptbVar.getMeasuredWidth() - (ptbVar.getMeasuredWidth() * 0.65f), M, ptbVar.getMeasuredWidth() - (ptbVar.getMeasuredWidth() * 0.1f), ptbVar.getMeasuredHeight() * 0.32f);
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
                        y47Var2.setBounds((int) rectF.left, ((int) rectF.top) - gl.M(2.0f), gl.M(f3) + ((int) rectF.right), gl.M(2.0f) + ((int) rectF.bottom));
                        y47Var2.Q = (int) (rectF.height() * f4);
                        y47Var2.c(canvas, paint2);
                    }
                    if (b2 == 0 || b2 == 3) {
                        float M3 = f10 + gl.M(5.0f);
                        float M4 = f6 + gl.M(f3) + M;
                        b = 3;
                        rectF.set(M3, M4, (f5 * (b2 == 3 ? 0.8f : 1.0f)) + M3, M4 + f6);
                    } else {
                        rectF.set(ptbVar.getMeasuredWidth() * 0.1f, ptbVar.getMeasuredHeight() * 0.35f, ptbVar.getMeasuredWidth() * 0.65f, ptbVar.getMeasuredHeight() * 0.55f);
                        b = 3;
                    }
                    if (b2 != 0 && b2 != b) {
                        y47Var.setBounds(((int) rectF.left) - gl.M(f3), ((int) rectF.top) - gl.M(f7), (int) rectF.right, gl.M(f7) + ((int) rectF.bottom));
                        y47Var.Q = (int) (rectF.height() * f4);
                        y47Var.c(canvas, paint3);
                        return;
                    }
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                    if (ptbVar.V != 0) {
                        float centerY = rectF.centerY();
                        float height = (rectF.height() / f7) + rectF.left;
                        float height2 = rectF.right - (rectF.height() / f7);
                        rectF.set(height - gl.M(8.0f), centerY - gl.M(8.0f), height + gl.M(8.0f), gl.M(8.0f) + centerY);
                        imageReceiver.k0(rectF);
                        imageReceiver.h(canvas, null);
                        Drawable drawable = this.e;
                        if (drawable == null) {
                            drawable = ptbVar.getContext().getDrawable(R.drawable.mini_replace_16).mutate();
                            this.e = drawable;
                        }
                        int i2 = (int) height2;
                        int i3 = (int) centerY;
                        drawable.setBounds(i2 - gl.M(8.0f), i3 - gl.M(8.0f), gl.M(8.0f) + i2, gl.M(8.0f) + i3);
                        this.e.draw(canvas);
                        return;
                    }
                    return;
                }
                return;
            }
            ptbVar.H.a.getClass();
        }
        if (ptbVar.U == null) {
            float f12 = ptbVar.b;
            canvas.drawRoundRect(rectF, f12, f12, ptbVar.s);
            canvas.save();
            noThemeStaticLayout = ptbVar.getNoThemeStaticLayout();
            canvas.translate((ptbVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, gl.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        nz3 nz3Var;
        Path path;
        int[] iArr;
        int i;
        ptb ptbVar = this.f;
        float f2 = ptbVar.b;
        Paint paint = ptbVar.r;
        if (this.d == null) {
            we2 we2Var = ptbVar.H;
            if (we2Var == null || (nz3Var = we2Var.a) == null || !nz3Var.l() || ptbVar.O == null) {
                canvas.drawRoundRect(ptbVar.w, f2, f2, ptbVar.s);
                return;
            }
            return;
        }
        canvas.save();
        path = ptbVar.x;
        canvas.clipPath(path);
        Drawable drawable = this.d;
        if (drawable instanceof BitmapDrawable) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = this.d.getIntrinsicHeight();
            if (intrinsicWidth / intrinsicHeight > ptbVar.getWidth() / ptbVar.getHeight()) {
                int width = (int) ((ptbVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                int width2 = (width - ptbVar.getWidth()) / 2;
                this.d.setBounds(width2, 0, width + width2, ptbVar.getHeight());
            } else {
                int height = (int) ((ptbVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                int height2 = (ptbVar.getHeight() - height) / 2;
                this.d.setBounds(0, height2, ptbVar.getWidth(), height + height2);
            }
        } else {
            drawable.setBounds(0, 0, ptbVar.getWidth(), ptbVar.getHeight());
        }
        this.d.setAlpha((int) (255.0f * f));
        this.d.draw(canvas);
        Drawable drawable2 = this.d;
        if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof pi7) && (i = (iArr = ((pi7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * f));
            float f3 = ptbVar.c;
            RectF rectF = gl.P;
            rectF.set(f3, f3, ptbVar.getWidth() - f3, ptbVar.getHeight() - f3);
            canvas.drawRoundRect(rectF, f2, f2, paint);
            paint.setAlpha(alpha);
        }
        canvas.restore();
    }
}
