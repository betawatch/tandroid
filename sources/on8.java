// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class on8 extends FrameLayout {
    public int H;
    public int I;
    public int J;
    public boolean K;
    public final /* synthetic */ pn8 L;
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public float d;
    public float e;
    public float f;
    public float h;
    public byte n;
    public float r;
    public float s;
    public int w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on8(pn8 pn8Var, Context context) {
        super(context);
        this.L = pn8Var;
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = 600.0f;
        this.e = 600.0f;
        this.f = -1.0f;
        this.h = -1.0f;
        this.n = (byte) 0;
        this.r = 0.0f;
        this.s = 0.0f;
        Paint paint = new Paint();
        this.a = paint;
        paint.setColor(1073412858);
        this.a.setStrokeWidth(cm.M(2.0f));
        this.a.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setColor(-1);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(-939524096);
        setBackgroundColor(-13421773);
        setOnTouchListener(new c7(this, (byte) 12));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        pn8 pn8Var = this.L;
        BitmapDrawable bitmapDrawable = pn8Var.b;
        if (bitmapDrawable != null) {
            try {
                int i = this.y;
                int i2 = this.H;
                bitmapDrawable.setBounds(i, i2, this.w + i, this.x + i2);
                pn8Var.b.draw(canvas);
            } catch (Throwable th) {
                pj4.g(th, true);
            }
        }
        canvas.drawRect(this.y, this.H, r0 + this.w, this.h, this.c);
        float f = this.y;
        float f2 = this.h;
        canvas.drawRect(f, f2, this.f, f2 + this.e, this.c);
        float f3 = this.f + this.d;
        float f4 = this.h;
        canvas.drawRect(f3, f4, this.y + this.w, f4 + this.e, this.c);
        canvas.drawRect(this.y, this.h + this.e, r0 + this.w, this.H + this.x, this.c);
        float f5 = this.f;
        float f6 = this.h;
        canvas.drawRect(f5, f6, f5 + this.d, f6 + this.e, this.a);
        int M = cm.M(1.0f);
        float f7 = M;
        float f8 = this.f + f7;
        float f9 = M * 3;
        canvas.drawRect(f8, this.h + f7, f8 + cm.M(20.0f), this.h + f9, this.b);
        float f10 = this.f;
        float f11 = this.h + f7;
        canvas.drawRect(f10 + f7, f11, f10 + f9, f11 + cm.M(20.0f), this.b);
        float M2 = ((this.f + this.d) - f7) - cm.M(20.0f);
        float f12 = this.h;
        canvas.drawRect(M2, f12 + f7, (this.f + this.d) - f7, f12 + f9, this.b);
        float f13 = this.f + this.d;
        float f14 = this.h + f7;
        canvas.drawRect(f13 - f9, f14, f13 - f7, f14 + cm.M(20.0f), this.b);
        canvas.drawRect(this.f + f7, ((this.h + this.e) - f7) - cm.M(20.0f), this.f + f9, (this.h + this.e) - f7, this.b);
        float f15 = this.f + f7;
        canvas.drawRect(f15, (this.h + this.e) - f9, f15 + cm.M(20.0f), (this.h + this.e) - f7, this.b);
        float M3 = ((this.f + this.d) - f7) - cm.M(20.0f);
        float f16 = this.h + this.e;
        canvas.drawRect(M3, f16 - f9, (this.f + this.d) - f7, f16 - f7, this.b);
        canvas.drawRect((this.f + this.d) - f9, ((this.h + this.e) - f7) - cm.M(20.0f), (this.f + this.d) - f7, (this.h + this.e) - f7, this.b);
        for (int i3 = 1; i3 < 3; i3++) {
            float f17 = this.f;
            float f18 = i3;
            float f19 = (this.d / 3.0f) * f18;
            float f20 = this.h;
            canvas.drawRect(f19 + f17, f20 + f7, f17 + f7 + f19, (f20 + this.e) - f7, this.b);
            float f21 = this.f;
            float B = y40.B(this.e, 3.0f, f18, this.h);
            canvas.drawRect(f21 + f7, B, (f21 - f7) + this.d, B + f7, this.b);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        pn8 pn8Var;
        Bitmap bitmap;
        super.onLayout(z, i, i2, i3, i4);
        this.I = (i3 - i) - cm.M(28.0f);
        int M = (i4 - i2) - cm.M(28.0f);
        this.J = M;
        if (this.I == 0 || M == 0 || (bitmap = (pn8Var = this.L).a) == null) {
            return;
        }
        float f = this.f - this.y;
        float f2 = this.w;
        float f3 = f / f2;
        float f4 = this.h - this.H;
        float f5 = this.x;
        float f6 = f4 / f5;
        float f7 = this.d / f2;
        float f8 = this.e / f5;
        float width = bitmap.getWidth();
        float height = pn8Var.a.getHeight();
        int i5 = this.I;
        float f9 = i5 / width;
        int i6 = this.J;
        if (f9 > i6 / height) {
            this.x = i6;
            this.w = (int) Math.ceil(width * r4);
        } else {
            this.w = i5;
            this.x = (int) Math.ceil(height * f9);
        }
        this.y = cm.M(14.0f) + ((this.I - this.w) / 2);
        int M2 = cm.M(14.0f) + ((this.J - this.x) / 2);
        this.H = M2;
        if (this.f != -1.0f || this.h != -1.0f) {
            float f10 = this.w;
            this.f = (f3 * f10) + this.y;
            float f11 = this.x;
            this.h = (f6 * f11) + M2;
            this.d = f7 * f10;
            this.e = f8 * f11;
        } else if (this.K) {
            this.h = M2;
            this.f = this.y;
            this.d = this.w;
            this.e = this.x;
        } else {
            if (this.w > this.x) {
                this.h = M2;
                this.f = cm.M(14.0f) + ((this.I - r9) / 2);
                float f12 = this.x;
                this.d = f12;
                this.e = f12;
            } else {
                this.f = this.y;
                this.h = cm.M(14.0f) + ((this.J - r7) / 2);
                float f13 = this.w;
                this.d = f13;
                this.e = f13;
            }
        }
        invalidate();
    }
}
