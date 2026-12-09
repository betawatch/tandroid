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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nzb {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ ozb f;

    public nzb(ozb ozbVar) {
        this.f = ozbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(2.0f));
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
        ozb ozbVar = this.f;
        ImageReceiver imageReceiver = ozbVar.Q;
        float f8 = ozbVar.e;
        n97 n97Var = ozbVar.T;
        n97 n97Var2 = ozbVar.S;
        float f9 = ozbVar.d;
        float f10 = ozbVar.c;
        byte b2 = ozbVar.L;
        RectF rectF = ozbVar.w;
        if (ozbVar.a0 || ozbVar.E != null) {
            mg2 mg2Var = ozbVar.H;
            f2 = 255.0f;
            int w0 = ozbVar.H.a.l() ? nwb.w0(nwb.Di, ozbVar.y) : ((q14) mg2Var.a.f.get(mg2Var.c)).j;
            Paint paint = this.a;
            paint.setColor(w0);
            paint.setAlpha((int) (ozbVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float A = bh4.A(1.0f, ozbVar.N, bm.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(A, A, ozbVar.getWidth() - A, ozbVar.getHeight() - A);
            float f11 = ozbVar.a;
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
        rectF.set(f10, f10, ozbVar.getWidth() - f10, ozbVar.getHeight() - f10);
        r14 r14Var = ozbVar.H.a;
        if (r14Var != null) {
            if (!r14Var.l()) {
                if (b2 != 4) {
                    if (b2 == 2) {
                        ozbVar.H.getClass();
                        return;
                    }
                    float M = bm.M(8.0f) + f10;
                    float M2 = bm.M(b2 == 3 ? 5.0f : 22.0f) + f10;
                    if (b2 == 0 || b2 == 3) {
                        f5 = f8;
                        rectF.set(M2, M, ((b2 == 3 ? 1.2f : 1.0f) * f5) + M2, M + f9);
                    } else {
                        M = 0.12f * ozbVar.getMeasuredHeight();
                        f5 = f8;
                        rectF.set(ozbVar.getMeasuredWidth() - (ozbVar.getMeasuredWidth() * 0.65f), M, ozbVar.getMeasuredWidth() - (ozbVar.getMeasuredWidth() * 0.1f), ozbVar.getMeasuredHeight() * 0.32f);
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
                        n97Var2.setBounds((int) rectF.left, ((int) rectF.top) - bm.M(2.0f), bm.M(f3) + ((int) rectF.right), bm.M(2.0f) + ((int) rectF.bottom));
                        n97Var2.Q = (int) (rectF.height() * f4);
                        n97Var2.c(canvas, paint2);
                    }
                    if (b2 == 0 || b2 == 3) {
                        float M3 = f10 + bm.M(5.0f);
                        float M4 = f6 + bm.M(f3) + M;
                        b = 3;
                        rectF.set(M3, M4, (f5 * (b2 == 3 ? 0.8f : 1.0f)) + M3, M4 + f6);
                    } else {
                        rectF.set(ozbVar.getMeasuredWidth() * 0.1f, ozbVar.getMeasuredHeight() * 0.35f, ozbVar.getMeasuredWidth() * 0.65f, ozbVar.getMeasuredHeight() * 0.55f);
                        b = 3;
                    }
                    if (b2 != 0 && b2 != b) {
                        n97Var.setBounds(((int) rectF.left) - bm.M(f3), ((int) rectF.top) - bm.M(f7), (int) rectF.right, bm.M(f7) + ((int) rectF.bottom));
                        n97Var.Q = (int) (rectF.height() * f4);
                        n97Var.c(canvas, paint3);
                        return;
                    }
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                    if (ozbVar.V != 0) {
                        float centerY = rectF.centerY();
                        float height = (rectF.height() / f7) + rectF.left;
                        float height2 = rectF.right - (rectF.height() / f7);
                        rectF.set(height - bm.M(8.0f), centerY - bm.M(8.0f), height + bm.M(8.0f), bm.M(8.0f) + centerY);
                        imageReceiver.k0(rectF);
                        imageReceiver.h(canvas, null);
                        Drawable drawable = this.e;
                        if (drawable == null) {
                            drawable = ozbVar.getContext().getDrawable(R.drawable.mini_replace_16).mutate();
                            this.e = drawable;
                        }
                        int i2 = (int) height2;
                        int i3 = (int) centerY;
                        drawable.setBounds(i2 - bm.M(8.0f), i3 - bm.M(8.0f), bm.M(8.0f) + i2, bm.M(8.0f) + i3);
                        this.e.draw(canvas);
                        return;
                    }
                    return;
                }
                return;
            }
            ozbVar.H.a.getClass();
        }
        if (ozbVar.U == null) {
            float f12 = ozbVar.b;
            canvas.drawRoundRect(rectF, f12, f12, ozbVar.s);
            canvas.save();
            noThemeStaticLayout = ozbVar.getNoThemeStaticLayout();
            canvas.translate((ozbVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, bm.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        r14 r14Var;
        Path path;
        int[] iArr;
        int i;
        ozb ozbVar = this.f;
        float f2 = ozbVar.b;
        Paint paint = ozbVar.r;
        if (this.d == null) {
            mg2 mg2Var = ozbVar.H;
            if (mg2Var == null || (r14Var = mg2Var.a) == null || !r14Var.l() || ozbVar.O == null) {
                canvas.drawRoundRect(ozbVar.w, f2, f2, ozbVar.s);
                return;
            }
            return;
        }
        canvas.save();
        path = ozbVar.x;
        canvas.clipPath(path);
        Drawable drawable = this.d;
        if (drawable instanceof BitmapDrawable) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = this.d.getIntrinsicHeight();
            if (intrinsicWidth / intrinsicHeight > ozbVar.getWidth() / ozbVar.getHeight()) {
                int width = (int) ((ozbVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                int width2 = (width - ozbVar.getWidth()) / 2;
                this.d.setBounds(width2, 0, width + width2, ozbVar.getHeight());
            } else {
                int height = (int) ((ozbVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                int height2 = (ozbVar.getHeight() - height) / 2;
                this.d.setBounds(0, height2, ozbVar.getWidth(), height + height2);
            }
        } else {
            drawable.setBounds(0, 0, ozbVar.getWidth(), ozbVar.getHeight());
        }
        this.d.setAlpha((int) (255.0f * f));
        this.d.draw(canvas);
        Drawable drawable2 = this.d;
        if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof kn7) && (i = (iArr = ((kn7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * f));
            float f3 = ozbVar.c;
            RectF rectF = bm.P;
            rectF.set(f3, f3, ozbVar.getWidth() - f3, ozbVar.getHeight() - f3);
            canvas.drawRoundRect(rectF, f2, f2, paint);
            paint.setAlpha(alpha);
        }
        canvas.restore();
    }
}
