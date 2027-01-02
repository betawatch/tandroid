// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n09 extends View {
    public final int a;
    public en b;
    public final Paint c;
    public long d;
    public dsb e;
    public String f;
    public float h;
    public float n;
    public float r;

    public n09(Context context, int i) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.n = 1.0f;
        this.r = 1.0f;
        this.a = i;
        paint.setColor(738197503);
    }

    public String getKey() {
        return this.f;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        en enVar = this.b;
        if (enVar != null) {
            enVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        en enVar = this.b;
        if (enVar != null) {
            enVar.o(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        vm vmVar;
        float f = isPressed() ? 1.0f : 0.0f;
        float f2 = this.h;
        if (f2 != f) {
            if (Math.abs(f2 - f) >= 0.02f) {
                float f3 = this.h;
                f = vd4.A(f, f3, 0.35f, f3);
            }
            this.h = f;
            invalidate();
        }
        float f4 = (1.0f - (this.h * 0.2f)) * this.n * this.r;
        if (f4 > 0.01f) {
            float width = getWidth() * 0.78f * f4;
            float width2 = getWidth() / 2.0f;
            float height = getHeight() / 2.0f;
            en enVar = this.b;
            if (enVar == null || (vmVar = enVar.k) == null || !vmVar.A()) {
                canvas.drawCircle(width2, height, 0.42f * width, this.c);
            }
            en enVar2 = this.b;
            if (enVar2 != null) {
                float f5 = width / 2.0f;
                enVar2.setBounds((int) (width2 - f5), (int) (height - f5), (int) (width2 + f5), (int) (height + f5));
                t09.b(canvas, this.b);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        setMeasuredDimension(size, size);
    }

    public void set(dsb dsbVar) {
        long j = dsbVar.id;
        if (j == 0) {
            if (this.b != null && isAttachedToWindow()) {
                this.b.o(this);
            }
            this.b = null;
            this.d = 0L;
            this.e = dsbVar;
            this.f = null;
            invalidate();
            return;
        }
        if (j != this.d || this.b == null) {
            if (this.b != null && isAttachedToWindow()) {
                this.b.o(this);
            }
            this.d = dsbVar.id;
            this.e = dsbVar;
            this.f = "c:" + dsbVar.id;
            this.b = en.l(this.a, 2, dsbVar);
            if (isAttachedToWindow()) {
                this.b.b(this);
            }
            setContentDescription(dsbVar.id + "");
            invalidate();
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (z != isPressed()) {
            super.setPressed(z);
            invalidate();
        }
    }
}
