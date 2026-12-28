// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bb1 extends View {
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final sd0 c;
    public final hm0 d;
    public final hm0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public long x;

    public bb1(Context context) {
        super(context);
        this.a = new ImageReceiver(this);
        this.b = new ImageReceiver(this);
        this.c = new sd0((wie) null);
        hm0 hm0Var = new hm0(9);
        this.d = hm0Var;
        hm0 hm0Var2 = new hm0(12);
        this.e = hm0Var2;
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint();
        this.h = paint2;
        paint2.setColor(TLObject.FLAG_31);
        paint.setColor(aje.v0(null, aje.Zg, false));
        hm0Var.a = 48.0f;
        hm0Var.b = 58.999996f;
        hm0Var2.a = 51.0f;
        hm0Var2.b = 61.0f;
        hm0Var.b();
        hm0Var2.b();
    }

    public final void a(TLObject tLObject) {
        yt5 yt5Var;
        yt5 a;
        sd0 sd0Var = this.c;
        sd0Var.q(tLObject);
        this.a.S(tLObject, sd0Var, null);
        if (tLObject instanceof qzc) {
            a = yt5.l(b6f.w0, 1, (qzc) tLObject);
        } else {
            if (!(tLObject instanceof tub)) {
                yt5Var = null;
                this.b.b0(yt5Var, "50_50_b", new ColorDrawable(aje.v0(null, aje.ch, false)), null, tLObject, 0);
                invalidate();
            }
            a = yt5.a(1, (tub) tLObject);
        }
        yt5Var = a;
        this.b.b0(yt5Var, "50_50_b", new ColorDrawable(aje.v0(null, aje.ch, false)), null, tLObject, 0);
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
        imageReceiver.g0(0.0f, 0.0f, f, height);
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
            hm0 hm0Var = this.e;
            hm0Var.e(f6, 1.0f);
            float f7 = this.n;
            hm0 hm0Var2 = this.d;
            hm0Var2.e(f7, 1.0f);
            float f8 = (((this.n * 0.8f) + 1.0f) * min2) / 100.0f;
            canvas.save();
            canvas.translate(f5, min3);
            canvas.scale(f8, f8);
            int i = (int) (this.s * 76.0f);
            Paint paint = this.f;
            paint.setAlpha(i);
            hm0Var.a(0.0f, 0.0f, canvas, paint);
            paint.setAlpha((int) (this.s * 110.0f));
            hm0Var2.a(0.0f, 0.0f, canvas, paint);
            canvas.restore();
        }
        float f9 = (this.n * 0.2f * this.s) + 1.0f;
        float f10 = min2 / 2.0f;
        ImageReceiver imageReceiver2 = this.a;
        imageReceiver2.o0((int) f10);
        imageReceiver2.g0(f5 - f10, min3 - f10, min2, min2);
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
