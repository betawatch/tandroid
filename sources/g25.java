// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class g25 extends pue {
    public final boolean a;
    public final Paint b = new Paint();
    public final Paint c;
    public final Paint d;
    public int e;
    public int f;
    public final /* synthetic */ k25 g;

    public g25(k25 k25Var, boolean z) {
        this.g = k25Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Paint(1);
        this.e = -1;
        this.f = -1;
        this.a = z;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    @Override // pue
    public final void b() {
        this.e = -1;
    }

    @Override // pue
    public final void c(Canvas canvas) {
        Paint paint;
        float f;
        Paint paint2;
        float f2;
        Paint paint3;
        k25 k25Var;
        float f3;
        float f4;
        k25 k25Var2 = this.g;
        Rect bounds = k25Var2.getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f5 = width;
        int ceil = (int) Math.ceil(f5 / 5.0f);
        float f6 = height;
        int ceil2 = (int) Math.ceil(f6 / 5.0f);
        boolean z = this.a;
        boolean z2 = z ? k25Var2.w : k25Var2.x;
        Paint paint4 = this.c;
        Paint paint5 = this.d;
        if (!z2 && this.e == width && this.f == height) {
            k25Var = k25Var2;
            paint2 = paint4;
            f2 = f5;
            paint3 = paint5;
        } else {
            int i = k25Var2.y;
            if (i == 1 || i == 4) {
                paint = paint4;
                f = f6;
            } else {
                paint = paint4;
                f = f5;
            }
            if (z) {
                l25 l25Var = k25Var2.E;
                l25Var.getClass();
                paint2 = paint;
                f2 = f5;
                paint3 = paint5;
                paint2.setShader(k25Var2.l(l25Var, f, 0.0f, -1, 5));
                l25 l25Var2 = k25Var2.F;
                l25Var2.getClass();
                paint3.setShader(k25Var2.l(l25Var2, f, 0.0f, k25Var2.I, 5));
                k25Var = k25Var2;
            } else {
                paint2 = paint;
                f2 = f5;
                paint3 = paint5;
                l25 l25Var3 = k25Var2.G;
                l25Var3.getClass();
                k25Var = k25Var2;
                paint3.setShader(k25Var2.l(l25Var3, f, 0.0f, k25Var2.K, 1));
            }
            this.e = width;
            this.f = height;
            if (z) {
                k25Var.w = false;
            } else {
                k25Var.x = false;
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
            canvas.drawColor((k25Var.I & 16777215) | (-16777216));
            canvas.save();
            canvas.scale(0.2f, 0.2f);
            float f9 = bounds.left;
            float f10 = k25Var.d;
            float f11 = f9 + f10;
            float f12 = bounds.top;
            float f13 = k25Var.e;
            float f14 = f12 + f13;
            canvas.translate(-f11, -f14);
            k25Var.f.e(f11, f14, bounds.right + f10, f13 + bounds.bottom, canvas);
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

    @Override // pue
    public final void e(float f) {
        this.b.setAlpha(Math.round(f * 255.0f));
    }
}
