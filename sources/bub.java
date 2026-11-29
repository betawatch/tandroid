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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bub {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ cub f;

    public bub(cub cubVar) {
        this.f = cubVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hm.L(2.0f));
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
        cub cubVar = this.f;
        ImageReceiver imageReceiver = cubVar.Q;
        float f8 = cubVar.e;
        s57 s57Var = cubVar.T;
        s57 s57Var2 = cubVar.S;
        float f9 = cubVar.d;
        float f10 = cubVar.c;
        byte b2 = cubVar.L;
        RectF rectF = cubVar.w;
        if (cubVar.a0 || cubVar.E != null) {
            tf2 tf2Var = cubVar.H;
            f2 = 255.0f;
            int v0 = cubVar.H.a.l() ? brb.v0(brb.Fi, cubVar.y) : ((i04) tf2Var.a.f.get(tf2Var.c)).j;
            Paint paint = this.a;
            paint.setColor(v0);
            paint.setAlpha((int) (cubVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float A = te4.A(1.0f, cubVar.N, hm.L(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(A, A, cubVar.getWidth() - A, cubVar.getHeight() - A);
            float f11 = cubVar.a;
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
        rectF.set(f10, f10, cubVar.getWidth() - f10, cubVar.getHeight() - f10);
        j04 j04Var = cubVar.H.a;
        if (j04Var != null) {
            if (!j04Var.l()) {
                if (b2 != 4) {
                    if (b2 == 2) {
                        cubVar.H.getClass();
                        return;
                    }
                    float L = hm.L(8.0f) + f10;
                    float L2 = hm.L(b2 == 3 ? 5.0f : 22.0f) + f10;
                    if (b2 == 0 || b2 == 3) {
                        f5 = f8;
                        rectF.set(L2, L, ((b2 == 3 ? 1.2f : 1.0f) * f5) + L2, L + f9);
                    } else {
                        L = 0.12f * cubVar.getMeasuredHeight();
                        f5 = f8;
                        rectF.set(cubVar.getMeasuredWidth() - (cubVar.getMeasuredWidth() * 0.65f), L, cubVar.getMeasuredWidth() - (cubVar.getMeasuredWidth() * 0.1f), cubVar.getMeasuredHeight() * 0.32f);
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
                        s57Var2.setBounds((int) rectF.left, ((int) rectF.top) - hm.L(2.0f), hm.L(f3) + ((int) rectF.right), hm.L(2.0f) + ((int) rectF.bottom));
                        s57Var2.Q = (int) (rectF.height() * f4);
                        s57Var2.c(canvas, paint2);
                    }
                    if (b2 == 0 || b2 == 3) {
                        float L3 = f10 + hm.L(5.0f);
                        float L4 = f6 + hm.L(f3) + L;
                        b = 3;
                        rectF.set(L3, L4, (f5 * (b2 == 3 ? 0.8f : 1.0f)) + L3, L4 + f6);
                    } else {
                        rectF.set(cubVar.getMeasuredWidth() * 0.1f, cubVar.getMeasuredHeight() * 0.35f, cubVar.getMeasuredWidth() * 0.65f, cubVar.getMeasuredHeight() * 0.55f);
                        b = 3;
                    }
                    if (b2 != 0 && b2 != b) {
                        s57Var.setBounds(((int) rectF.left) - hm.L(f3), ((int) rectF.top) - hm.L(f7), (int) rectF.right, hm.L(f7) + ((int) rectF.bottom));
                        s57Var.Q = (int) (rectF.height() * f4);
                        s57Var.c(canvas, paint3);
                        return;
                    }
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                    if (cubVar.V != 0) {
                        float centerY = rectF.centerY();
                        float height = (rectF.height() / f7) + rectF.left;
                        float height2 = rectF.right - (rectF.height() / f7);
                        rectF.set(height - hm.L(8.0f), centerY - hm.L(8.0f), height + hm.L(8.0f), hm.L(8.0f) + centerY);
                        imageReceiver.k0(rectF);
                        imageReceiver.h(canvas, null);
                        Drawable drawable = this.e;
                        if (drawable == null) {
                            drawable = cubVar.getContext().getDrawable(R.drawable.mini_replace_16).mutate();
                            this.e = drawable;
                        }
                        int i2 = (int) height2;
                        int i3 = (int) centerY;
                        drawable.setBounds(i2 - hm.L(8.0f), i3 - hm.L(8.0f), hm.L(8.0f) + i2, hm.L(8.0f) + i3);
                        this.e.draw(canvas);
                        return;
                    }
                    return;
                }
                return;
            }
            cubVar.H.a.getClass();
        }
        if (cubVar.U == null) {
            float f12 = cubVar.b;
            canvas.drawRoundRect(rectF, f12, f12, cubVar.s);
            canvas.save();
            noThemeStaticLayout = cubVar.getNoThemeStaticLayout();
            canvas.translate((cubVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, hm.L(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        j04 j04Var;
        Path path;
        int[] iArr;
        int i;
        cub cubVar = this.f;
        float f2 = cubVar.b;
        Paint paint = cubVar.r;
        if (this.d == null) {
            tf2 tf2Var = cubVar.H;
            if (tf2Var == null || (j04Var = tf2Var.a) == null || !j04Var.l() || cubVar.O == null) {
                canvas.drawRoundRect(cubVar.w, f2, f2, cubVar.s);
                return;
            }
            return;
        }
        canvas.save();
        path = cubVar.x;
        canvas.clipPath(path);
        Drawable drawable = this.d;
        if (drawable instanceof BitmapDrawable) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = this.d.getIntrinsicHeight();
            if (intrinsicWidth / intrinsicHeight > cubVar.getWidth() / cubVar.getHeight()) {
                int width = (int) ((cubVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                int width2 = (width - cubVar.getWidth()) / 2;
                this.d.setBounds(width2, 0, width + width2, cubVar.getHeight());
            } else {
                int height = (int) ((cubVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                int height2 = (cubVar.getHeight() - height) / 2;
                this.d.setBounds(0, height2, cubVar.getWidth(), height + height2);
            }
        } else {
            drawable.setBounds(0, 0, cubVar.getWidth(), cubVar.getHeight());
        }
        this.d.setAlpha((int) (255.0f * f));
        this.d.draw(canvas);
        Drawable drawable2 = this.d;
        if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof lj7) && (i = (iArr = ((lj7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * f));
            float f3 = cubVar.c;
            RectF rectF = hm.P;
            rectF.set(f3, f3, cubVar.getWidth() - f3, cubVar.getHeight() - f3);
            canvas.drawRoundRect(rectF, f2, f2, paint);
            paint.setAlpha(alpha);
        }
        canvas.restore();
    }
}
