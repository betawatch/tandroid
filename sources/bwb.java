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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bwb {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ cwb f;

    public bwb(cwb cwbVar) {
        this.f = cwbVar;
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
        cwb cwbVar = this.f;
        ImageReceiver imageReceiver = cwbVar.Q;
        float f8 = cwbVar.e;
        z67 z67Var = cwbVar.T;
        z67 z67Var2 = cwbVar.S;
        float f9 = cwbVar.d;
        float f10 = cwbVar.c;
        byte b2 = cwbVar.L;
        RectF rectF = cwbVar.w;
        if (cwbVar.a0 || cwbVar.E != null) {
            qf2 qf2Var = cwbVar.H;
            f2 = 255.0f;
            int v0 = cwbVar.H.a.l() ? ctb.v0(ctb.Fi, cwbVar.y) : ((m04) qf2Var.a.f.get(qf2Var.c)).j;
            Paint paint = this.a;
            paint.setColor(v0);
            paint.setAlpha((int) (cwbVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float A = of4.A(1.0f, cwbVar.N, gl.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(A, A, cwbVar.getWidth() - A, cwbVar.getHeight() - A);
            float f11 = cwbVar.a;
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
        rectF.set(f10, f10, cwbVar.getWidth() - f10, cwbVar.getHeight() - f10);
        n04 n04Var = cwbVar.H.a;
        if (n04Var != null) {
            if (!n04Var.l()) {
                if (b2 != 4) {
                    if (b2 == 2) {
                        cwbVar.H.getClass();
                        return;
                    }
                    float M = gl.M(8.0f) + f10;
                    float M2 = gl.M(b2 == 3 ? 5.0f : 22.0f) + f10;
                    if (b2 == 0 || b2 == 3) {
                        f5 = f8;
                        rectF.set(M2, M, ((b2 == 3 ? 1.2f : 1.0f) * f5) + M2, M + f9);
                    } else {
                        M = 0.12f * cwbVar.getMeasuredHeight();
                        f5 = f8;
                        rectF.set(cwbVar.getMeasuredWidth() - (cwbVar.getMeasuredWidth() * 0.65f), M, cwbVar.getMeasuredWidth() - (cwbVar.getMeasuredWidth() * 0.1f), cwbVar.getMeasuredHeight() * 0.32f);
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
                        z67Var2.setBounds((int) rectF.left, ((int) rectF.top) - gl.M(2.0f), gl.M(f3) + ((int) rectF.right), gl.M(2.0f) + ((int) rectF.bottom));
                        z67Var2.Q = (int) (rectF.height() * f4);
                        z67Var2.c(canvas, paint2);
                    }
                    if (b2 == 0 || b2 == 3) {
                        float M3 = f10 + gl.M(5.0f);
                        float M4 = f6 + gl.M(f3) + M;
                        b = 3;
                        rectF.set(M3, M4, (f5 * (b2 == 3 ? 0.8f : 1.0f)) + M3, M4 + f6);
                    } else {
                        rectF.set(cwbVar.getMeasuredWidth() * 0.1f, cwbVar.getMeasuredHeight() * 0.35f, cwbVar.getMeasuredWidth() * 0.65f, cwbVar.getMeasuredHeight() * 0.55f);
                        b = 3;
                    }
                    if (b2 != 0 && b2 != b) {
                        z67Var.setBounds(((int) rectF.left) - gl.M(f3), ((int) rectF.top) - gl.M(f7), (int) rectF.right, gl.M(f7) + ((int) rectF.bottom));
                        z67Var.Q = (int) (rectF.height() * f4);
                        z67Var.c(canvas, paint3);
                        return;
                    }
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                    if (cwbVar.V != 0) {
                        float centerY = rectF.centerY();
                        float height = (rectF.height() / f7) + rectF.left;
                        float height2 = rectF.right - (rectF.height() / f7);
                        rectF.set(height - gl.M(8.0f), centerY - gl.M(8.0f), height + gl.M(8.0f), gl.M(8.0f) + centerY);
                        imageReceiver.k0(rectF);
                        imageReceiver.h(canvas, null);
                        Drawable drawable = this.e;
                        if (drawable == null) {
                            drawable = cwbVar.getContext().getDrawable(R.drawable.mini_replace_16).mutate();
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
            cwbVar.H.a.getClass();
        }
        if (cwbVar.U == null) {
            float f12 = cwbVar.b;
            canvas.drawRoundRect(rectF, f12, f12, cwbVar.s);
            canvas.save();
            noThemeStaticLayout = cwbVar.getNoThemeStaticLayout();
            canvas.translate((cwbVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, gl.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        n04 n04Var;
        Path path;
        int[] iArr;
        int i;
        cwb cwbVar = this.f;
        float f2 = cwbVar.b;
        Paint paint = cwbVar.r;
        if (this.d == null) {
            qf2 qf2Var = cwbVar.H;
            if (qf2Var == null || (n04Var = qf2Var.a) == null || !n04Var.l() || cwbVar.O == null) {
                canvas.drawRoundRect(cwbVar.w, f2, f2, cwbVar.s);
                return;
            }
            return;
        }
        canvas.save();
        path = cwbVar.x;
        canvas.clipPath(path);
        Drawable drawable = this.d;
        if (drawable instanceof BitmapDrawable) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = this.d.getIntrinsicHeight();
            if (intrinsicWidth / intrinsicHeight > cwbVar.getWidth() / cwbVar.getHeight()) {
                int width = (int) ((cwbVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                int width2 = (width - cwbVar.getWidth()) / 2;
                this.d.setBounds(width2, 0, width + width2, cwbVar.getHeight());
            } else {
                int height = (int) ((cwbVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                int height2 = (cwbVar.getHeight() - height) / 2;
                this.d.setBounds(0, height2, cwbVar.getWidth(), height + height2);
            }
        } else {
            drawable.setBounds(0, 0, cwbVar.getWidth(), cwbVar.getHeight());
        }
        this.d.setAlpha((int) (255.0f * f));
        this.d.draw(canvas);
        Drawable drawable2 = this.d;
        if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof tk7) && (i = (iArr = ((tk7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * f));
            float f3 = cwbVar.c;
            RectF rectF = gl.P;
            rectF.set(f3, f3, cwbVar.getWidth() - f3, cwbVar.getHeight() - f3);
            canvas.drawRoundRect(rectF, f2, f2, paint);
            paint.setAlpha(alpha);
        }
        canvas.restore();
    }
}
