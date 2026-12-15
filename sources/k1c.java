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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class k1c {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ l1c f;

    public k1c(l1c l1cVar) {
        this.f = l1cVar;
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
        l1c l1cVar = this.f;
        ImageReceiver imageReceiver = l1cVar.Q;
        float f8 = l1cVar.e;
        ca7 ca7Var = l1cVar.T;
        ca7 ca7Var2 = l1cVar.S;
        float f9 = l1cVar.d;
        float f10 = l1cVar.c;
        byte b2 = l1cVar.L;
        RectF rectF = l1cVar.w;
        if (l1cVar.a0 || l1cVar.E != null) {
            ug2 ug2Var = l1cVar.H;
            f2 = 255.0f;
            int u0 = l1cVar.H.a.l() ? gyb.u0(gyb.xi, l1cVar.y) : ((e24) ug2Var.a.f.get(ug2Var.c)).j;
            Paint paint = this.a;
            paint.setColor(u0);
            paint.setAlpha((int) (l1cVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float z = jo4.z(1.0f, l1cVar.N, bm.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(z, z, l1cVar.getWidth() - z, l1cVar.getHeight() - z);
            float f11 = l1cVar.a;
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
        rectF.set(f10, f10, l1cVar.getWidth() - f10, l1cVar.getHeight() - f10);
        f24 f24Var = l1cVar.H.a;
        if (f24Var != null) {
            if (!f24Var.l()) {
                if (b2 != 4) {
                    if (b2 == 2) {
                        l1cVar.H.getClass();
                        return;
                    }
                    float M = bm.M(8.0f) + f10;
                    float M2 = bm.M(b2 == 3 ? 5.0f : 22.0f) + f10;
                    if (b2 == 0 || b2 == 3) {
                        f5 = f8;
                        rectF.set(M2, M, ((b2 == 3 ? 1.2f : 1.0f) * f5) + M2, M + f9);
                    } else {
                        M = 0.12f * l1cVar.getMeasuredHeight();
                        f5 = f8;
                        rectF.set(l1cVar.getMeasuredWidth() - (l1cVar.getMeasuredWidth() * 0.65f), M, l1cVar.getMeasuredWidth() - (l1cVar.getMeasuredWidth() * 0.1f), l1cVar.getMeasuredHeight() * 0.32f);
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
                        ca7Var2.setBounds((int) rectF.left, ((int) rectF.top) - bm.M(2.0f), bm.M(f3) + ((int) rectF.right), bm.M(2.0f) + ((int) rectF.bottom));
                        ca7Var2.Q = (int) (rectF.height() * f4);
                        ca7Var2.c(canvas, paint2);
                    }
                    if (b2 == 0 || b2 == 3) {
                        float M3 = f10 + bm.M(5.0f);
                        float M4 = f6 + bm.M(f3) + M;
                        b = 3;
                        rectF.set(M3, M4, (f5 * (b2 == 3 ? 0.8f : 1.0f)) + M3, M4 + f6);
                    } else {
                        rectF.set(l1cVar.getMeasuredWidth() * 0.1f, l1cVar.getMeasuredHeight() * 0.35f, l1cVar.getMeasuredWidth() * 0.65f, l1cVar.getMeasuredHeight() * 0.55f);
                        b = 3;
                    }
                    if (b2 != 0 && b2 != b) {
                        ca7Var.setBounds(((int) rectF.left) - bm.M(f3), ((int) rectF.top) - bm.M(f7), (int) rectF.right, bm.M(f7) + ((int) rectF.bottom));
                        ca7Var.Q = (int) (rectF.height() * f4);
                        ca7Var.c(canvas, paint3);
                        return;
                    }
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                    if (l1cVar.V != 0) {
                        float centerY = rectF.centerY();
                        float height = (rectF.height() / f7) + rectF.left;
                        float height2 = rectF.right - (rectF.height() / f7);
                        rectF.set(height - bm.M(8.0f), centerY - bm.M(8.0f), height + bm.M(8.0f), bm.M(8.0f) + centerY);
                        imageReceiver.k0(rectF);
                        imageReceiver.h(canvas, null);
                        Drawable drawable = this.e;
                        if (drawable == null) {
                            drawable = l1cVar.getContext().getDrawable(R.drawable.mini_replace_16).mutate();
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
            l1cVar.H.a.getClass();
        }
        if (l1cVar.U == null) {
            float f12 = l1cVar.b;
            canvas.drawRoundRect(rectF, f12, f12, l1cVar.s);
            canvas.save();
            noThemeStaticLayout = l1cVar.getNoThemeStaticLayout();
            canvas.translate((l1cVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, bm.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        f24 f24Var;
        Path path;
        int[] iArr;
        int i;
        l1c l1cVar = this.f;
        float f2 = l1cVar.b;
        Paint paint = l1cVar.r;
        if (this.d == null) {
            ug2 ug2Var = l1cVar.H;
            if (ug2Var == null || (f24Var = ug2Var.a) == null || !f24Var.l() || l1cVar.O == null) {
                canvas.drawRoundRect(l1cVar.w, f2, f2, l1cVar.s);
                return;
            }
            return;
        }
        canvas.save();
        path = l1cVar.x;
        canvas.clipPath(path);
        Drawable drawable = this.d;
        if (drawable instanceof BitmapDrawable) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = this.d.getIntrinsicHeight();
            if (intrinsicWidth / intrinsicHeight > l1cVar.getWidth() / l1cVar.getHeight()) {
                int width = (int) ((l1cVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                int width2 = (width - l1cVar.getWidth()) / 2;
                this.d.setBounds(width2, 0, width + width2, l1cVar.getHeight());
            } else {
                int height = (int) ((l1cVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                int height2 = (l1cVar.getHeight() - height) / 2;
                this.d.setBounds(0, height2, l1cVar.getWidth(), height + height2);
            }
        } else {
            drawable.setBounds(0, 0, l1cVar.getWidth(), l1cVar.getHeight());
        }
        this.d.setAlpha((int) (255.0f * f));
        this.d.draw(canvas);
        Drawable drawable2 = this.d;
        if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof ao7) && (i = (iArr = ((ao7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * f));
            float f3 = l1cVar.c;
            RectF rectF = bm.P;
            rectF.set(f3, f3, l1cVar.getWidth() - f3, l1cVar.getHeight() - f3);
            canvas.drawRoundRect(rectF, f2, f2, paint);
            paint.setAlpha(alpha);
        }
        canvas.restore();
    }
}
