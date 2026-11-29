// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class q05 extends bre {
    public final boolean a;
    public final Paint b = new Paint();
    public final Paint c;
    public final Paint d;
    public int e;
    public int f;
    public final /* synthetic */ u05 g;

    public q05(u05 u05Var, boolean z) {
        this.g = u05Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Paint(1);
        this.e = -1;
        this.f = -1;
        this.a = z;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    @Override // bre
    public final void b() {
        this.e = -1;
    }

    @Override // bre
    public final void c(Canvas canvas) {
        Paint paint;
        Paint paint2;
        float f;
        float f2;
        u05 u05Var = this.g;
        Rect bounds = u05Var.getBounds();
        int width = bounds.width();
        int height = bounds.height();
        float f3 = width;
        int ceil = (int) Math.ceil(f3 / 5.0f);
        float f4 = height;
        int ceil2 = (int) Math.ceil(f4 / 5.0f);
        boolean z = this.a;
        boolean z2 = z ? u05Var.w : u05Var.x;
        Paint paint3 = this.c;
        Paint paint4 = this.d;
        if (!z2 && this.e == width && this.f == height) {
            paint = paint3;
            paint2 = paint4;
        } else {
            int i = u05Var.y;
            float f5 = (i == 1 || i == 4) ? f4 : f3;
            if (z) {
                v05 v05Var = u05Var.E;
                v05Var.getClass();
                paint2 = paint4;
                paint = paint3;
                paint.setShader(u05Var.l(v05Var, f5, 0.0f, -1, 5));
                v05 v05Var2 = u05Var.F;
                v05Var2.getClass();
                paint2.setShader(u05Var.l(v05Var2, f5, 0.0f, u05Var.I, 5));
            } else {
                paint = paint3;
                paint2 = paint4;
                v05 v05Var3 = u05Var.G;
                v05Var3.getClass();
                paint2.setShader(u05Var.l(v05Var3, f5, 0.0f, u05Var.K, 5));
            }
            this.e = width;
            this.f = height;
            if (z) {
                u05Var.w = false;
            } else {
                u05Var.x = false;
            }
        }
        canvas.save();
        canvas.scale(5.0f, 5.0f);
        float f6 = ceil;
        float f7 = ceil2;
        Paint paint5 = paint;
        Paint paint6 = paint2;
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, f6, f7, this.b);
        if (z) {
            canvas.drawColor((u05Var.I & 16777215) | (-16777216));
            canvas.save();
            canvas.scale(0.2f, 0.2f);
            float f8 = bounds.left;
            float f9 = u05Var.d;
            float f10 = f8 + f9;
            float f11 = bounds.top;
            float f12 = u05Var.e;
            float f13 = f11 + f12;
            canvas.translate(-f10, -f13);
            u05Var.f.e(f10, f13, bounds.right + f9, f12 + bounds.bottom, canvas);
            canvas.restore();
            f = f6;
            f2 = f7;
            canvas.drawRect(0.0f, 0.0f, f, f2, paint5);
        } else {
            f = f6;
            f2 = f7;
        }
        canvas.drawRect(0.0f, 0.0f, f, f2, paint6);
        canvas.restoreToCount(saveLayer);
        canvas.restore();
    }

    @Override // bre
    public final void e(float f) {
        this.b.setAlpha(Math.round(f * 255.0f));
    }
}
