// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class q45 extends kze {
    public final boolean a;
    public final Paint b = new Paint();
    public final Paint c;
    public final Paint d;
    public int e;
    public int f;
    public final /* synthetic */ u45 g;

    public q45(u45 u45Var, boolean z) {
        this.g = u45Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Paint(1);
        this.e = -1;
        this.f = -1;
        this.a = z;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    @Override // kze
    public final void b() {
        this.e = -1;
    }

    @Override // kze
    public final void c(Canvas canvas) {
        Paint paint;
        float f;
        Paint paint2;
        float f2;
        Paint paint3;
        u45 u45Var;
        float f3;
        float f4;
        u45 u45Var2 = this.g;
        Rect bounds = u45Var2.getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f5 = width;
        int ceil = (int) Math.ceil(f5 / 5.0f);
        float f6 = height;
        int ceil2 = (int) Math.ceil(f6 / 5.0f);
        boolean z = this.a;
        boolean z2 = z ? u45Var2.w : u45Var2.x;
        Paint paint4 = this.c;
        Paint paint5 = this.d;
        if (!z2 && this.e == width && this.f == height) {
            u45Var = u45Var2;
            paint2 = paint4;
            f2 = f5;
            paint3 = paint5;
        } else {
            int i = u45Var2.y;
            if (i == 1 || i == 4) {
                paint = paint4;
                f = f6;
            } else {
                paint = paint4;
                f = f5;
            }
            if (z) {
                v45 v45Var = u45Var2.E;
                v45Var.getClass();
                paint2 = paint;
                f2 = f5;
                paint3 = paint5;
                paint2.setShader(u45Var2.l(v45Var, f, 0.0f, -1, 5));
                v45 v45Var2 = u45Var2.F;
                v45Var2.getClass();
                paint3.setShader(u45Var2.l(v45Var2, f, 0.0f, u45Var2.I, 5));
                u45Var = u45Var2;
            } else {
                paint2 = paint;
                f2 = f5;
                paint3 = paint5;
                v45 v45Var3 = u45Var2.G;
                v45Var3.getClass();
                u45Var = u45Var2;
                paint3.setShader(u45Var2.l(v45Var3, f, 0.0f, u45Var2.K, 1));
            }
            this.e = width;
            this.f = height;
            if (z) {
                u45Var.w = false;
            } else {
                u45Var.x = false;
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
            canvas.drawColor((u45Var.I & 16777215) | (-16777216));
            canvas.save();
            canvas.scale(0.2f, 0.2f);
            float f9 = bounds.left;
            float f10 = u45Var.d;
            float f11 = f9 + f10;
            float f12 = bounds.top;
            float f13 = u45Var.e;
            float f14 = f12 + f13;
            canvas.translate(-f11, -f14);
            u45Var.f.J(f11, f14, bounds.right + f10, f13 + bounds.bottom, canvas);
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

    @Override // kze
    public final void e(float f) {
        this.b.setAlpha(Math.round(f * 255.0f));
    }
}
