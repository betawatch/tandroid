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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hya extends View {
    public float E;
    public float F;
    public final Camera G;
    public final cn3 H;
    public final RectF I;
    public cya a;
    public cya b;
    public cya c;
    public float d;
    public float e;
    public float f;
    public boolean h;
    public boolean n;
    public boolean r;
    public bya s;
    public bya w;
    public bya x;
    public float y;

    public hya(Context context) {
        super(context);
        this.G = new Camera();
        this.H = new cn3((byte) 8);
        this.I = new RectF();
    }

    public final void a(Canvas canvas, bya byaVar, float f, float f2, float f3, int[] iArr, int[] iArr2, int[] iArr3) {
        if (byaVar != null) {
            Matrix matrix = byaVar.d;
            Paint paint = byaVar.c;
            float f4 = (f - 0.5f) / 1.5f;
            float l = Utilities.l(1.0f - Math.abs(f4));
            float max = Math.max(0.8f * f2, hl.M(180.0f));
            float v = dp1.v(f4, max, 1.8f, f2 / 2.0f);
            float min = Math.min(hl.M(176.0f), f3) / 2.0f;
            float f5 = v - max;
            float f6 = v + max;
            canvas.saveLayerAlpha(f5, 0.0f, f6, f3, lq7.d4, 31);
            matrix.reset();
            matrix.postTranslate(v, min);
            byaVar.e.setLocalMatrix(matrix);
            paint.setAlpha((int) (l * 255.0f));
            canvas.drawRect(f5, 0.0f, f6, f3, paint);
            canvas.save();
            float M = hl.M(90.0f);
            RectF rectF = this.I;
            rectF.set(f5, 0.0f, f5 + M, f3);
            cn3 cn3Var = this.H;
            cn3Var.r(canvas, rectF, 0, 1.0f);
            rectF.set(f6 - M, 0.0f, f6, f3);
            cn3Var.r(canvas, rectF, 2, 1.0f);
            canvas.restore();
            canvas.restore();
            for (int i = 0; i < iArr.length; i++) {
                float width = (getWidth() / (iArr.length - 1)) * i;
                iArr[i] = xrb.v(iArr[i], xrb.p1(l * ((width < f5 || width > f6) ? 0.0f : Math.min(Utilities.l((width - f5) / max), Utilities.l(1.0f - ((width - (f6 - max)) / max)))), byaVar.g));
            }
            for (int i2 = 0; i2 < iArr2.length; i2++) {
                float width2 = (getWidth() / (iArr2.length - 1)) * i2;
                iArr2[i2] = xrb.v(iArr2[i2], xrb.p1(l * ((width2 < f5 || width2 > f6) ? 0.0f : Math.min(Utilities.l((width2 - f5) / max), Utilities.l(1.0f - ((width2 - (f6 - max)) / max)))), byaVar.f));
            }
            for (int i3 = 0; i3 < iArr3.length; i3++) {
                float width3 = (getWidth() / (iArr2.length - 1)) * i3;
                iArr3[i3] = xrb.v(iArr3[i3], xrb.p1(l * ((width3 < f5 || width3 > f6) ? 0.0f : Math.min(Utilities.l((width3 - f5) / max), Utilities.l(1.0f - ((width3 - (f6 - max)) / max)))), byaVar.h));
            }
        }
    }

    public final void b(Canvas canvas, cya cyaVar, float f, boolean z) {
        if (cyaVar == null) {
            return;
        }
        ImageReceiver imageReceiver = cyaVar.d;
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
        float width = (getWidth() / 2.0f) - (hl.M(220.0f) * f7);
        float M = hl.M(80.0f);
        float S1 = hl.S1(0.85f, 1.0f, l);
        float M2 = hl.M(160.0f);
        canvas.save();
        float f8 = ((M2 / 2.0f) * f7) + width;
        canvas.translate(f8, M);
        Camera camera = this.G;
        camera.save();
        camera.rotateY(f7 * (-30.0f));
        camera.applyToCanvas(canvas);
        camera.restore();
        canvas.translate(-f8, -M);
        float f9 = M2 * S1;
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
