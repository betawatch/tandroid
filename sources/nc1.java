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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nc1 extends View {
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final le0 c;
    public final gn0 d;
    public final gn0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public boolean w;
    public long x;

    public nc1(Context context) {
        super(context);
        this.a = new ImageReceiver(this);
        this.b = new ImageReceiver(this);
        this.c = new le0((z6c) null);
        gn0 gn0Var = new gn0(9);
        this.d = gn0Var;
        gn0 gn0Var2 = new gn0(12);
        this.e = gn0Var2;
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint();
        this.h = paint2;
        paint2.setColor(TLObject.FLAG_31);
        paint.setColor(d7c.v0(null, d7c.Zg, false));
        gn0Var.a = 48.0f;
        gn0Var.b = 58.999996f;
        gn0Var2.a = 51.0f;
        gn0Var2.b = 61.0f;
        gn0Var.b();
        gn0Var2.b();
    }

    public final void a(TLObject tLObject) {
        tz5 tz5Var;
        tz5 a;
        le0 le0Var = this.c;
        le0Var.o(tLObject);
        this.a.T(tLObject, le0Var, null);
        if (tLObject instanceof TLRPC.User) {
            a = tz5.l(yuc.w0, 1, (TLRPC.User) tLObject);
        } else {
            if (!(tLObject instanceof TLRPC.Chat)) {
                tz5Var = null;
                this.b.c0(tz5Var, "50_50_b", new ColorDrawable(d7c.v0(null, d7c.ch, false)), null, tLObject, 0);
                invalidate();
            }
            a = tz5.a(1, (TLRPC.Chat) tLObject);
        }
        tz5Var = a;
        this.b.c0(tz5Var, "50_50_b", new ColorDrawable(d7c.v0(null, d7c.ch, false)), null, tLObject, 0);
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
            gn0 gn0Var = this.e;
            gn0Var.e(f6, 1.0f);
            float f7 = this.n;
            gn0 gn0Var2 = this.d;
            gn0Var2.e(f7, 1.0f);
            float f8 = (((this.n * 0.8f) + 1.0f) * min2) / 100.0f;
            canvas.save();
            canvas.translate(f5, min3);
            canvas.scale(f8, f8);
            int i = (int) (this.s * 76.0f);
            Paint paint = this.f;
            paint.setAlpha(i);
            gn0Var.a(0.0f, 0.0f, canvas, paint);
            paint.setAlpha((int) (this.s * 110.0f));
            gn0Var2.a(0.0f, 0.0f, canvas, paint);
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
