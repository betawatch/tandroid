// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class h25 extends oue {
    public final boolean a;
    public final Paint b = new Paint();
    public final Paint c;
    public final Paint d;
    public int e;
    public int f;
    public final /* synthetic */ l25 g;

    public h25(l25 l25Var, boolean z) {
        this.g = l25Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Paint(1);
        this.e = -1;
        this.f = -1;
        this.a = z;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    @Override // oue
    public final void b() {
        this.e = -1;
    }

    @Override // oue
    public final void c(Canvas canvas) {
        Paint paint;
        float f;
        Paint paint2;
        float f2;
        Paint paint3;
        l25 l25Var;
        float f3;
        float f4;
        l25 l25Var2 = this.g;
        Rect bounds = l25Var2.getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f5 = width;
        int ceil = (int) Math.ceil(f5 / 5.0f);
        float f6 = height;
        int ceil2 = (int) Math.ceil(f6 / 5.0f);
        boolean z = this.a;
        boolean z2 = z ? l25Var2.w : l25Var2.x;
        Paint paint4 = this.c;
        Paint paint5 = this.d;
        if (!z2 && this.e == width && this.f == height) {
            l25Var = l25Var2;
            paint2 = paint4;
            f2 = f5;
            paint3 = paint5;
        } else {
            int i = l25Var2.y;
            if (i == 1 || i == 4) {
                paint = paint4;
                f = f6;
            } else {
                paint = paint4;
                f = f5;
            }
            if (z) {
                m25 m25Var = l25Var2.E;
                m25Var.getClass();
                paint2 = paint;
                f2 = f5;
                paint3 = paint5;
                paint2.setShader(l25Var2.l(m25Var, f, 0.0f, -1, 5));
                m25 m25Var2 = l25Var2.F;
                m25Var2.getClass();
                paint3.setShader(l25Var2.l(m25Var2, f, 0.0f, l25Var2.I, 5));
                l25Var = l25Var2;
            } else {
                paint2 = paint;
                f2 = f5;
                paint3 = paint5;
                m25 m25Var3 = l25Var2.G;
                m25Var3.getClass();
                l25Var = l25Var2;
                paint3.setShader(l25Var2.l(m25Var3, f, 0.0f, l25Var2.K, 1));
            }
            this.e = width;
            this.f = height;
            if (z) {
                l25Var.w = false;
            } else {
                l25Var.x = false;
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
            canvas.drawColor((l25Var.I & 16777215) | (-16777216));
            canvas.save();
            canvas.scale(0.2f, 0.2f);
            float f9 = bounds.left;
            float f10 = l25Var.d;
            float f11 = f9 + f10;
            float f12 = bounds.top;
            float f13 = l25Var.e;
            float f14 = f12 + f13;
            canvas.translate(-f11, -f14);
            l25Var.f.e(f11, f14, bounds.right + f10, f13 + bounds.bottom, canvas);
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

    @Override // oue
    public final void e(float f) {
        this.b.setAlpha(Math.round(f * 255.0f));
    }
}
