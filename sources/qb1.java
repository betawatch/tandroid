// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qb1 extends View {
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final ld0 c;
    public final gm0 d;
    public final gm0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public long x;

    public qb1(Context context) {
        super(context);
        this.a = new ImageReceiver(this);
        this.b = new ImageReceiver(this);
        this.c = new ld0((f6c) null);
        gm0 gm0Var = new gm0(9);
        this.d = gm0Var;
        gm0 gm0Var2 = new gm0(12);
        this.e = gm0Var2;
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint();
        this.h = paint2;
        paint2.setColor(TLObject.FLAG_31);
        paint.setColor(j6c.v0(null, j6c.Zg, false));
        gm0Var.a = 48.0f;
        gm0Var.b = 58.999996f;
        gm0Var2.a = 51.0f;
        gm0Var2.b = 61.0f;
        gm0Var.b();
        gm0Var2.b();
    }

    public final void a(TLObject tLObject) {
        qy5 qy5Var;
        qy5 a;
        ld0 ld0Var = this.c;
        ld0Var.o(tLObject);
        this.a.T(tLObject, ld0Var, null);
        if (tLObject instanceof TLRPC.User) {
            a = qy5.l(ztc.w0, 1, (TLRPC.User) tLObject);
        } else {
            if (!(tLObject instanceof TLRPC.Chat)) {
                qy5Var = null;
                this.b.c0(qy5Var, "50_50_b", new ColorDrawable(j6c.v0(null, j6c.ch, false)), null, tLObject, 0);
                invalidate();
            }
            a = qy5.a(1, (TLRPC.Chat) tLObject);
        }
        qy5Var = a;
        this.b.c0(qy5Var, "50_50_b", new ColorDrawable(j6c.v0(null, j6c.ch, false)), null, tLObject, 0);
        invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.H();
        this.b.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        this.b.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        float f = width;
        float height = getHeight();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(0.0f, 0.0f, f, height);
        imageReceiver.g(canvas);
        canvas.drawRect(0.0f, 0.0f, f, height, this.h);
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.x;
        long min = j == 0 ? 16L : Math.min(48L, uptimeMillis - j);
        this.x = uptimeMillis;
        float f2 = this.n;
        float f3 = min;
        this.n = (Math.min(1.0f, f3 / 120.0f) * (this.r - f2)) + f2;
        float f4 = this.s;
        this.s = (Math.min(1.0f, f3 / 200.0f) * ((this.w ? 1.0f : 0.0f) - f4)) + f4;
        float min2 = Math.min(width, r8) * 0.42f;
        float f5 = f / 2.0f;
        float min3 = (height / 2.0f) - (Math.min(width, r8) * 0.04f);
        if (this.s > 0.01f) {
            float f6 = this.n;
            gm0 gm0Var = this.e;
            gm0Var.e(f6, 1.0f);
            float f7 = this.n;
            gm0 gm0Var2 = this.d;
            gm0Var2.e(f7, 1.0f);
            float f8 = (((this.n * 0.8f) + 1.0f) * min2) / 100.0f;
            canvas.save();
            canvas.translate(f5, min3);
            canvas.scale(f8, f8);
            int i = (int) (this.s * 76.0f);
            Paint paint = this.f;
            paint.setAlpha(i);
            gm0Var.a(0.0f, 0.0f, canvas, paint);
            paint.setAlpha((int) (this.s * 110.0f));
            gm0Var2.a(0.0f, 0.0f, canvas, paint);
            canvas.restore();
        }
        float f9 = (this.n * 0.2f * this.s) + 1.0f;
        float f10 = min2 / 2.0f;
        ImageReceiver imageReceiver2 = this.a;
        imageReceiver2.p0((int) f10);
        imageReceiver2.h0(f5 - f10, min3 - f10, min2, min2);
        canvas.save();
        canvas.scale(f9, f9, f5, min3);
        imageReceiver2.g(canvas);
        canvas.restore();
        if (this.s > 0.01f || Math.abs(this.r - this.n) > 0.005f) {
            invalidate();
        } else {
            this.x = 0L;
        }
    }
}
