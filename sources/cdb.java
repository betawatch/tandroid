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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class cdb extends View {
    public float H;
    public float I;
    public final Camera J;
    public final z63 K;
    public final RectF L;
    public xcb a;
    public xcb b;
    public xcb c;
    public float d;
    public float e;
    public float f;
    public boolean h;
    public boolean n;
    public boolean r;
    public wcb s;
    public wcb w;
    public wcb x;
    public float y;

    public cdb(Context context) {
        super(context);
        this.J = new Camera();
        this.K = new z63((byte) 13);
        this.L = new RectF();
    }

    public final void a(Canvas canvas, wcb wcbVar, float f, float f2, float f3, int[] iArr, int[] iArr2, int[] iArr3) {
        if (wcbVar != null) {
            Matrix matrix = wcbVar.d;
            Paint paint = wcbVar.c;
            float f4 = (f - 0.5f) / 1.5f;
            float l = Utilities.l(1.0f - Math.abs(f4));
            float max = Math.max(0.8f * f2, cn.M(180.0f));
            float f5 = bs1.f(f4, max, 1.8f, f2 / 2.0f);
            float min = Math.min(cn.M(176.0f), f3) / 2.0f;
            float f6 = f5 - max;
            float f7 = f5 + max;
            canvas.saveLayerAlpha(f6, 0.0f, f7, f3, v28.d4, 31);
            matrix.reset();
            matrix.postTranslate(f5, min);
            wcbVar.e.setLocalMatrix(matrix);
            paint.setAlpha((int) (l * 255.0f));
            canvas.drawRect(f6, 0.0f, f7, f3, paint);
            canvas.save();
            float M = cn.M(90.0f);
            RectF rectF = this.L;
            rectF.set(f6, 0.0f, f6 + M, f3);
            z63 z63Var = this.K;
            z63Var.l(canvas, rectF, 0, 1.0f);
            rectF.set(f7 - M, 0.0f, f7, f3);
            z63Var.l(canvas, rectF, 2, 1.0f);
            canvas.restore();
            canvas.restore();
            for (int i = 0; i < iArr.length; i++) {
                float width = (getWidth() / (iArr.length - 1)) * i;
                iArr[i] = d7c.s(iArr[i], d7c.q1(l * ((width < f6 || width > f7) ? 0.0f : Math.min(Utilities.l((width - f6) / max), Utilities.l(1.0f - ((width - (f7 - max)) / max)))), wcbVar.g));
            }
            for (int i2 = 0; i2 < iArr2.length; i2++) {
                float width2 = (getWidth() / (iArr2.length - 1)) * i2;
                iArr2[i2] = d7c.s(iArr2[i2], d7c.q1(l * ((width2 < f6 || width2 > f7) ? 0.0f : Math.min(Utilities.l((width2 - f6) / max), Utilities.l(1.0f - ((width2 - (f7 - max)) / max)))), wcbVar.f));
            }
            for (int i3 = 0; i3 < iArr3.length; i3++) {
                float width3 = (getWidth() / (iArr2.length - 1)) * i3;
                iArr3[i3] = d7c.s(iArr3[i3], d7c.q1(l * ((width3 < f6 || width3 > f7) ? 0.0f : Math.min(Utilities.l((width3 - f6) / max), Utilities.l(1.0f - ((width3 - (f7 - max)) / max)))), wcbVar.h));
            }
        }
    }

    public final void b(Canvas canvas, xcb xcbVar, float f, boolean z) {
        if (xcbVar == null) {
            return;
        }
        ImageReceiver imageReceiver = xcbVar.d;
        float f2 = f;
        if (z) {
            f2 = Math.max(0.5f, f2);
        }
        float f3 = imageReceiver.O0;
        float f4 = imageReceiver.P0;
        float f5 = imageReceiver.Q0;
        float f6 = imageReceiver.R0;
        float alpha = imageReceiver.getAlpha();
        float f7 = (f2 - 0.5f) / 1.5f;
        float l = Utilities.l(1.0f - Math.abs(f7));
        float width = (getWidth() / 2.0f) - (cn.M(220.0f) * f7);
        float M = cn.M(80.0f);
        float V1 = cn.V1(0.85f, 1.0f, l);
        float M2 = cn.M(160.0f);
        canvas.save();
        float f8 = ((M2 / 2.0f) * f7) + width;
        canvas.translate(f8, M);
        Camera camera = this.J;
        camera.save();
        camera.rotateY(f7 * (-30.0f));
        camera.applyToCanvas(canvas);
        camera.restore();
        canvas.translate(-f8, -M);
        float f9 = M2 * V1;
        float f10 = f9 / 2.0f;
        imageReceiver.h0(width - f10, M - f10, f9, f9);
        imageReceiver.setAlpha(l);
        imageReceiver.g(canvas);
        imageReceiver.h0(f3, f4, f5, f6);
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
        this.I = 0.0f;
        this.H = 0.0f;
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
