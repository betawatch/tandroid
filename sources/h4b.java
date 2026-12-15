// default package

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class h4b extends View {
    public float E;
    public float F;
    public final Camera G;
    public final lp3 H;
    public final RectF I;
    public c4b a;
    public c4b b;
    public c4b c;
    public float d;
    public float e;
    public float f;
    public boolean h;
    public boolean n;
    public boolean r;
    public b4b s;
    public b4b w;
    public b4b x;
    public float y;

    public h4b(Context context) {
        super(context);
        this.G = new Camera();
        this.H = new lp3((byte) 8);
        this.I = new RectF();
    }

    public final void a(Canvas canvas, b4b b4bVar, float f, float f2, float f3, int[] iArr, int[] iArr2, int[] iArr3) {
        if (b4bVar != null) {
            Matrix matrix = b4bVar.d;
            Paint paint = b4bVar.c;
            float f4 = (f - 0.5f) / 1.5f;
            float l = Utilities.l(1.0f - Math.abs(f4));
            float max = Math.max(0.8f * f2, bm.M(180.0f));
            float i = ds1.i(f4, max, 1.8f, f2 / 2.0f);
            float min = Math.min(bm.M(176.0f), f3) / 2.0f;
            float f5 = i - max;
            float f6 = i + max;
            canvas.saveLayerAlpha(f5, 0.0f, f6, f3, sv7.d4, 31);
            matrix.reset();
            matrix.postTranslate(i, min);
            b4bVar.e.setLocalMatrix(matrix);
            paint.setAlpha((int) (l * 255.0f));
            canvas.drawRect(f5, 0.0f, f6, f3, paint);
            canvas.save();
            float M = bm.M(90.0f);
            RectF rectF = this.I;
            rectF.set(f5, 0.0f, f5 + M, f3);
            lp3 lp3Var = this.H;
            lp3Var.q(canvas, rectF, 0, 1.0f);
            rectF.set(f6 - M, 0.0f, f6, f3);
            lp3Var.q(canvas, rectF, 2, 1.0f);
            canvas.restore();
            canvas.restore();
            for (int i2 = 0; i2 < iArr.length; i2++) {
                float width = (getWidth() / (iArr.length - 1)) * i2;
                iArr[i2] = eyb.s(iArr[i2], eyb.p1(l * ((width < f5 || width > f6) ? 0.0f : Math.min(Utilities.l((width - f5) / max), Utilities.l(1.0f - ((width - (f6 - max)) / max)))), b4bVar.g));
            }
            for (int i3 = 0; i3 < iArr2.length; i3++) {
                float width2 = (getWidth() / (iArr2.length - 1)) * i3;
                iArr2[i3] = eyb.s(iArr2[i3], eyb.p1(l * ((width2 < f5 || width2 > f6) ? 0.0f : Math.min(Utilities.l((width2 - f5) / max), Utilities.l(1.0f - ((width2 - (f6 - max)) / max)))), b4bVar.f));
            }
            for (int i4 = 0; i4 < iArr3.length; i4++) {
                float width3 = (getWidth() / (iArr2.length - 1)) * i4;
                iArr3[i4] = eyb.s(iArr3[i4], eyb.p1(l * ((width3 < f5 || width3 > f6) ? 0.0f : Math.min(Utilities.l((width3 - f5) / max), Utilities.l(1.0f - ((width3 - (f6 - max)) / max)))), b4bVar.h));
            }
        }
    }

    public final void b(Canvas canvas, c4b c4bVar, float f, boolean z) {
        if (c4bVar == null) {
            return;
        }
        ImageReceiver imageReceiver = c4bVar.d;
        float f2 = f;
        if (z) {
            f2 = Math.max(0.5f, f2);
        }
        float f3 = imageReceiver.L0;
        float f4 = imageReceiver.M0;
        float f5 = imageReceiver.N0;
        float f6 = imageReceiver.O0;
        float alpha = imageReceiver.getAlpha();
        float f7 = (f2 - 0.5f) / 1.5f;
        float l = Utilities.l(1.0f - Math.abs(f7));
        float width = (getWidth() / 2.0f) - (bm.M(220.0f) * f7);
        float M = bm.M(80.0f);
        float U1 = bm.U1(0.85f, 1.0f, l);
        float M2 = bm.M(160.0f);
        canvas.save();
        float f8 = ((M2 / 2.0f) * f7) + width;
        canvas.translate(f8, M);
        Camera camera = this.G;
        camera.save();
        camera.rotateY(f7 * (-30.0f));
        camera.applyToCanvas(canvas);
        camera.restore();
        canvas.translate(-f8, -M);
        float f9 = M2 * U1;
        float f10 = f9 / 2.0f;
        imageReceiver.i0(width - f10, M - f10, f9, f9);
        imageReceiver.setAlpha(l);
        imageReceiver.h(canvas, null);
        imageReceiver.i0(f3, f4, f5, f6);
        imageReceiver.setAlpha(alpha);
        canvas.restore();
    }

    public final void c() {
        boolean z = (this.a == null && this.b == null && this.c == null && this.s == null && this.w == null && this.x == null) ? false : true;
        this.c = null;
        this.b = null;
        this.a = null;
        this.f = 0.0f;
        this.e = 0.0f;
        this.d = 0.0f;
        this.r = false;
        this.n = false;
        this.h = false;
        this.x = null;
        this.w = null;
        this.s = null;
        this.F = 0.0f;
        this.E = 0.0f;
        this.y = 0.0f;
        if (z) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        b(canvas, this.a, this.d, this.h);
        b(canvas, this.b, this.e, this.n);
        b(canvas, this.c, this.f, this.r);
    }
}
