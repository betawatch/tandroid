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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ltd {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ mtd f;

    public ltd(mtd mtdVar) {
        this.f = mtdVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(2.0f));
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
        mtd mtdVar = this.f;
        ImageReceiver imageReceiver = mtdVar.T;
        float f8 = mtdVar.e;
        hg7 hg7Var = mtdVar.W;
        hg7 hg7Var2 = mtdVar.V;
        float f9 = mtdVar.d;
        float f10 = mtdVar.c;
        byte b2 = mtdVar.O;
        RectF rectF = mtdVar.w;
        if (mtdVar.d0 || mtdVar.H != null) {
            ri2 ri2Var = mtdVar.K;
            f2 = 255.0f;
            int u0 = mtdVar.K.a.m() ? fqd.u0(fqd.xi, mtdVar.y) : ((z54) ri2Var.a.f.get(ri2Var.c)).j;
            Paint paint = this.a;
            paint.setColor(u0);
            paint.setAlpha((int) (mtdVar.Q * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float z = jl4.z(1.0f, mtdVar.Q, an.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(z, z, mtdVar.getWidth() - z, mtdVar.getHeight() - z);
            float f11 = mtdVar.a;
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
        rectF.set(f10, f10, mtdVar.getWidth() - f10, mtdVar.getHeight() - f10);
        a64 a64Var = mtdVar.K.a;
        if (a64Var != null) {
            if (!a64Var.m()) {
                if (b2 != 4) {
                    if (b2 == 2) {
                        mtdVar.K.getClass();
                        return;
                    }
                    float M = an.M(8.0f) + f10;
                    float M2 = an.M(b2 == 3 ? 5.0f : 22.0f) + f10;
                    if (b2 == 0 || b2 == 3) {
                        f5 = f8;
                        rectF.set(M2, M, ((b2 == 3 ? 1.2f : 1.0f) * f5) + M2, M + f9);
                    } else {
                        M = 0.12f * mtdVar.getMeasuredHeight();
                        f5 = f8;
                        rectF.set(mtdVar.getMeasuredWidth() - (mtdVar.getMeasuredWidth() * 0.65f), M, mtdVar.getMeasuredWidth() - (mtdVar.getMeasuredWidth() * 0.1f), mtdVar.getMeasuredHeight() * 0.32f);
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
                        hg7Var2.setBounds((int) rectF.left, ((int) rectF.top) - an.M(2.0f), an.M(f3) + ((int) rectF.right), an.M(2.0f) + ((int) rectF.bottom));
                        hg7Var2.Q = (int) (rectF.height() * f4);
                        hg7Var2.c(canvas, paint2);
                    }
                    if (b2 == 0 || b2 == 3) {
                        float M3 = f10 + an.M(5.0f);
                        float M4 = f6 + an.M(f3) + M;
                        b = 3;
                        rectF.set(M3, M4, (f5 * (b2 == 3 ? 0.8f : 1.0f)) + M3, M4 + f6);
                    } else {
                        rectF.set(mtdVar.getMeasuredWidth() * 0.1f, mtdVar.getMeasuredHeight() * 0.35f, mtdVar.getMeasuredWidth() * 0.65f, mtdVar.getMeasuredHeight() * 0.55f);
                        b = 3;
                    }
                    if (b2 != 0 && b2 != b) {
                        hg7Var.setBounds(((int) rectF.left) - an.M(f3), ((int) rectF.top) - an.M(f7), (int) rectF.right, an.M(f7) + ((int) rectF.bottom));
                        hg7Var.Q = (int) (rectF.height() * f4);
                        hg7Var.c(canvas, paint3);
                        return;
                    }
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                    if (mtdVar.b0 != 0) {
                        float centerY = rectF.centerY();
                        float height = (rectF.height() / f7) + rectF.left;
                        float height2 = rectF.right - (rectF.height() / f7);
                        rectF.set(height - an.M(8.0f), centerY - an.M(8.0f), height + an.M(8.0f), an.M(8.0f) + centerY);
                        imageReceiver.j0(rectF);
                        imageReceiver.g(canvas);
                        Drawable drawable = this.e;
                        if (drawable == null) {
                            drawable = mtdVar.getContext().getDrawable(R.drawable.mini_replace_16).mutate();
                            this.e = drawable;
                        }
                        int i2 = (int) height2;
                        int i3 = (int) centerY;
                        drawable.setBounds(i2 - an.M(8.0f), i3 - an.M(8.0f), an.M(8.0f) + i2, an.M(8.0f) + i3);
                        this.e.draw(canvas);
                        return;
                    }
                    return;
                }
                return;
            }
            mtdVar.K.a.getClass();
        }
        if (mtdVar.a0 == null) {
            float f12 = mtdVar.b;
            canvas.drawRoundRect(rectF, f12, f12, mtdVar.s);
            canvas.save();
            noThemeStaticLayout = mtdVar.getNoThemeStaticLayout();
            canvas.translate((mtdVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, an.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        a64 a64Var;
        Path path;
        int[] iArr;
        int i;
        mtd mtdVar = this.f;
        float f2 = mtdVar.b;
        Paint paint = mtdVar.r;
        if (this.d == null) {
            ri2 ri2Var = mtdVar.K;
            if (ri2Var == null || (a64Var = ri2Var.a) == null || !a64Var.m() || mtdVar.R == null) {
                canvas.drawRoundRect(mtdVar.w, f2, f2, mtdVar.s);
                return;
            }
            return;
        }
        canvas.save();
        path = mtdVar.x;
        canvas.clipPath(path);
        Drawable drawable = this.d;
        if (drawable instanceof BitmapDrawable) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = this.d.getIntrinsicHeight();
            if (intrinsicWidth / intrinsicHeight > mtdVar.getWidth() / mtdVar.getHeight()) {
                int width = (int) ((mtdVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                int width2 = (width - mtdVar.getWidth()) / 2;
                this.d.setBounds(width2, 0, width + width2, mtdVar.getHeight());
            } else {
                int height = (int) ((mtdVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                int height2 = (mtdVar.getHeight() - height) / 2;
                this.d.setBounds(0, height2, mtdVar.getWidth(), height + height2);
            }
        } else {
            drawable.setBounds(0, 0, mtdVar.getWidth(), mtdVar.getHeight());
        }
        this.d.setAlpha((int) (255.0f * f));
        this.d.draw(canvas);
        Drawable drawable2 = this.d;
        if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof lu7) && (i = (iArr = ((lu7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * f));
            float f3 = mtdVar.c;
            RectF rectF = an.P;
            rectF.set(f3, f3, mtdVar.getWidth() - f3, mtdVar.getHeight() - f3);
            canvas.drawRoundRect(rectF, f2, f2, paint);
            paint.setAlpha(alpha);
        }
        canvas.restore();
    }
}
