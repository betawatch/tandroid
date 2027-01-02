// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class p15 extends oyh {
    public final boolean a;
    public final Paint b = new Paint();
    public final Paint c;
    public final Paint d;
    public int e;
    public int f;
    public final /* synthetic */ t15 g;

    public p15(t15 t15Var, boolean z) {
        this.g = t15Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Paint(1);
        this.e = -1;
        this.f = -1;
        this.a = z;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    @Override // oyh
    public final void b() {
        this.e = -1;
    }

    @Override // oyh
    public final void c(Canvas canvas) {
        Paint paint;
        float f;
        Paint paint2;
        float f2;
        Paint paint3;
        t15 t15Var;
        float f3;
        float f4;
        t15 t15Var2 = this.g;
        Rect bounds = t15Var2.getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f5 = width;
        int ceil = (int) Math.ceil(f5 / 5.0f);
        float f6 = height;
        int ceil2 = (int) Math.ceil(f6 / 5.0f);
        boolean z = this.a;
        boolean z2 = z ? t15Var2.w : t15Var2.x;
        Paint paint4 = this.c;
        Paint paint5 = this.d;
        if (!z2 && this.e == width && this.f == height) {
            t15Var = t15Var2;
            paint2 = paint4;
            f2 = f5;
            paint3 = paint5;
        } else {
            int i = t15Var2.y;
            if (i == 1 || i == 4) {
                paint = paint4;
                f = f6;
            } else {
                paint = paint4;
                f = f5;
            }
            if (z) {
                u15 u15Var = t15Var2.H;
                u15Var.getClass();
                paint2 = paint;
                f2 = f5;
                paint3 = paint5;
                paint2.setShader(t15Var2.l(u15Var, f, 0.0f, -1, 5));
                u15 u15Var2 = t15Var2.I;
                u15Var2.getClass();
                paint3.setShader(t15Var2.l(u15Var2, f, 0.0f, t15Var2.L, 5));
                t15Var = t15Var2;
            } else {
                paint2 = paint;
                f2 = f5;
                paint3 = paint5;
                u15 u15Var3 = t15Var2.J;
                u15Var3.getClass();
                t15Var = t15Var2;
                paint3.setShader(t15Var2.l(u15Var3, f, 0.0f, t15Var2.N, 1));
            }
            this.e = width;
            this.f = height;
            if (z) {
                t15Var.w = false;
            } else {
                t15Var.x = false;
            }
        }
        Paint paint6 = this.b;
        if (!z) {
            paint3.setAlpha(paint6.getAlpha());
            canvas.drawRect(0.0f, 0.0f, f2, f6, paint3);
            return;
        }
        Paint paint7 = paint3;
        canvas.save();
        canvas.scale(5.0f, 5.0f);
        float f7 = ceil;
        float f8 = ceil2;
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, f7, f8, paint6);
        if (z) {
            canvas.drawColor((t15Var.L & 16777215) | (-16777216));
            canvas.save();
            canvas.scale(0.2f, 0.2f);
            float f9 = bounds.left;
            float f10 = t15Var.d;
            float f11 = f9 + f10;
            float f12 = bounds.top;
            float f13 = t15Var.e;
            float f14 = f12 + f13;
            canvas.translate(-f11, -f14);
            t15Var.f.f(f11, f14, bounds.right + f10, f13 + bounds.bottom, canvas);
            canvas.restore();
            f3 = f7;
            f4 = f8;
            canvas.drawRect(0.0f, 0.0f, f3, f4, paint2);
        } else {
            f3 = f7;
            f4 = f8;
        }
        canvas.drawRect(0.0f, 0.0f, f3, f4, paint7);
        canvas.restoreToCount(saveLayer);
        canvas.restore();
    }

    @Override // oyh
    public final void e(float f) {
        this.b.setAlpha(Math.round(f * 255.0f));
    }
}
