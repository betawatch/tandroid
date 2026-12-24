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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class u3c {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public Drawable d;
    public Drawable e;
    public final /* synthetic */ v3c f;

    public u3c(v3c v3cVar) {
        this.f = v3cVar;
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
        v3c v3cVar = this.f;
        ImageReceiver imageReceiver = v3cVar.Q;
        float f8 = v3cVar.e;
        eb7 eb7Var = v3cVar.T;
        eb7 eb7Var2 = v3cVar.S;
        float f9 = v3cVar.d;
        float f10 = v3cVar.c;
        byte b2 = v3cVar.L;
        RectF rectF = v3cVar.w;
        if (v3cVar.a0 || v3cVar.E != null) {
            ug2 ug2Var = v3cVar.H;
            f2 = 255.0f;
            int u0 = v3cVar.H.a.l() ? p0c.u0(p0c.xi, v3cVar.y) : ((d24) ug2Var.a.f.get(ug2Var.c)).j;
            Paint paint = this.a;
            paint.setColor(u0);
            paint.setAlpha((int) (v3cVar.N * f * 255.0f));
            f3 = 4.0f;
            f4 = 0.5f;
            float z = ho4.z(1.0f, v3cVar.N, bm.M(4.0f), paint.getStrokeWidth() * 0.5f);
            rectF.set(z, z, v3cVar.getWidth() - z, v3cVar.getHeight() - z);
            float f11 = v3cVar.a;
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
        rectF.set(f10, f10, v3cVar.getWidth() - f10, v3cVar.getHeight() - f10);
        e24 e24Var = v3cVar.H.a;
        if (e24Var != null) {
            if (!e24Var.l()) {
                if (b2 != 4) {
                    if (b2 == 2) {
                        v3cVar.H.getClass();
                        return;
                    }
                    float M = bm.M(8.0f) + f10;
                    float M2 = bm.M(b2 == 3 ? 5.0f : 22.0f) + f10;
                    if (b2 == 0 || b2 == 3) {
                        f5 = f8;
                        rectF.set(M2, M, ((b2 == 3 ? 1.2f : 1.0f) * f5) + M2, M + f9);
                    } else {
                        M = 0.12f * v3cVar.getMeasuredHeight();
                        f5 = f8;
                        rectF.set(v3cVar.getMeasuredWidth() - (v3cVar.getMeasuredWidth() * 0.65f), M, v3cVar.getMeasuredWidth() - (v3cVar.getMeasuredWidth() * 0.1f), v3cVar.getMeasuredHeight() * 0.32f);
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
                        eb7Var2.setBounds((int) rectF.left, ((int) rectF.top) - bm.M(2.0f), bm.M(f3) + ((int) rectF.right), bm.M(2.0f) + ((int) rectF.bottom));
                        eb7Var2.Q = (int) (rectF.height() * f4);
                        eb7Var2.c(canvas, paint2);
                    }
                    if (b2 == 0 || b2 == 3) {
                        float M3 = f10 + bm.M(5.0f);
                        float M4 = f6 + bm.M(f3) + M;
                        b = 3;
                        rectF.set(M3, M4, (f5 * (b2 == 3 ? 0.8f : 1.0f)) + M3, M4 + f6);
                    } else {
                        rectF.set(v3cVar.getMeasuredWidth() * 0.1f, v3cVar.getMeasuredHeight() * 0.35f, v3cVar.getMeasuredWidth() * 0.65f, v3cVar.getMeasuredHeight() * 0.55f);
                        b = 3;
                    }
                    if (b2 != 0 && b2 != b) {
                        eb7Var.setBounds(((int) rectF.left) - bm.M(f3), ((int) rectF.top) - bm.M(f7), (int) rectF.right, bm.M(f7) + ((int) rectF.bottom));
                        eb7Var.Q = (int) (rectF.height() * f4);
                        eb7Var.c(canvas, paint3);
                        return;
                    }
                    canvas.drawRoundRect(rectF, rectF.height() * f4, rectF.height() * f4, paint3);
                    if (v3cVar.V != 0) {
                        float centerY = rectF.centerY();
                        float height = (rectF.height() / f7) + rectF.left;
                        float height2 = rectF.right - (rectF.height() / f7);
                        rectF.set(height - bm.M(8.0f), centerY - bm.M(8.0f), height + bm.M(8.0f), bm.M(8.0f) + centerY);
                        imageReceiver.i0(rectF);
                        imageReceiver.g(canvas);
                        Drawable drawable = this.e;
                        if (drawable == null) {
                            drawable = v3cVar.getContext().getDrawable(R.drawable.mini_replace_16).mutate();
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
            v3cVar.H.a.getClass();
        }
        if (v3cVar.U == null) {
            float f12 = v3cVar.b;
            canvas.drawRoundRect(rectF, f12, f12, v3cVar.s);
            canvas.save();
            noThemeStaticLayout = v3cVar.getNoThemeStaticLayout();
            canvas.translate((v3cVar.getWidth() - noThemeStaticLayout.getWidth()) * f4, bm.M(18.0f));
            noThemeStaticLayout.draw(canvas);
            canvas.restore();
        }
    }

    public final void b(Canvas canvas, float f) {
        e24 e24Var;
        Path path;
        int[] iArr;
        int i;
        v3c v3cVar = this.f;
        float f2 = v3cVar.b;
        Paint paint = v3cVar.r;
        if (this.d == null) {
            ug2 ug2Var = v3cVar.H;
            if (ug2Var == null || (e24Var = ug2Var.a) == null || !e24Var.l() || v3cVar.O == null) {
                canvas.drawRoundRect(v3cVar.w, f2, f2, v3cVar.s);
                return;
            }
            return;
        }
        canvas.save();
        path = v3cVar.x;
        canvas.clipPath(path);
        Drawable drawable = this.d;
        if (drawable instanceof BitmapDrawable) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = this.d.getIntrinsicHeight();
            if (intrinsicWidth / intrinsicHeight > v3cVar.getWidth() / v3cVar.getHeight()) {
                int width = (int) ((v3cVar.getWidth() * intrinsicHeight) / intrinsicWidth);
                int width2 = (width - v3cVar.getWidth()) / 2;
                this.d.setBounds(width2, 0, width + width2, v3cVar.getHeight());
            } else {
                int height = (int) ((v3cVar.getHeight() * intrinsicHeight) / intrinsicWidth);
                int height2 = (v3cVar.getHeight() - height) / 2;
                this.d.setBounds(0, height2, v3cVar.getWidth(), height + height2);
            }
        } else {
            drawable.setBounds(0, 0, v3cVar.getWidth(), v3cVar.getHeight());
        }
        this.d.setAlpha((int) (255.0f * f));
        this.d.draw(canvas);
        Drawable drawable2 = this.d;
        if ((drawable2 instanceof ColorDrawable) || ((drawable2 instanceof cp7) && (i = (iArr = ((cp7) drawable2).a)[0]) == iArr[1] && i == iArr[2] && i == iArr[3])) {
            int alpha = paint.getAlpha();
            paint.setAlpha((int) (alpha * f));
            float f3 = v3cVar.c;
            RectF rectF = bm.P;
            rectF.set(f3, f3, v3cVar.getWidth() - f3, v3cVar.getHeight() - f3);
            canvas.drawRoundRect(rectF, f2, f2, paint);
            paint.setAlpha(alpha);
        }
        canvas.restore();
    }
}
