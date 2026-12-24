// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rg9 extends View {
    public final int a;
    public rn b;
    public final Paint c;
    public long d;
    public TLRPC.Document e;
    public String f;
    public float h;
    public float n;
    public float r;

    public rg9(Context context, int i) {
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
        rn rnVar = this.b;
        if (rnVar != null) {
            rnVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rn rnVar = this.b;
        if (rnVar != null) {
            rnVar.o(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        in inVar;
        float f = isPressed() ? 1.0f : 0.0f;
        float f2 = this.h;
        if (f2 != f) {
            if (Math.abs(f2 - f) >= 0.02f) {
                float f3 = this.h;
                f = rl4.z(f, f3, 0.35f, f3);
            }
            this.h = f;
            invalidate();
        }
        float f4 = (1.0f - (this.h * 0.2f)) * this.n * this.r;
        if (f4 > 0.01f) {
            float width = getWidth() * 0.78f * f4;
            float width2 = getWidth() / 2.0f;
            float height = getHeight() / 2.0f;
            rn rnVar = this.b;
            if (rnVar == null || (inVar = rnVar.k) == null || !inVar.A()) {
                canvas.drawCircle(width2, height, 0.42f * width, this.c);
            }
            rn rnVar2 = this.b;
            if (rnVar2 != null) {
                float f5 = width / 2.0f;
                rnVar2.setBounds((int) (width2 - f5), (int) (height - f5), (int) (width2 + f5), (int) (height + f5));
                xg9.b(canvas, this.b);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        setMeasuredDimension(size, size);
    }

    public void set(TLRPC.Document document) {
        long j = document.id;
        if (j == 0) {
            if (this.b != null && isAttachedToWindow()) {
                this.b.o(this);
            }
            this.b = null;
            this.d = 0L;
            this.e = document;
            this.f = null;
            invalidate();
            return;
        }
        if (j != this.d || this.b == null) {
            if (this.b != null && isAttachedToWindow()) {
                this.b.o(this);
            }
            this.d = document.id;
            this.e = document;
            this.f = "c:" + document.id;
            this.b = rn.l(this.a, 2, document);
            if (isAttachedToWindow()) {
                this.b.b(this);
            }
            setContentDescription(document.id + "");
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
