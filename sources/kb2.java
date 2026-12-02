// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class kb2 extends TextView {
    public w0b a;
    private final Path b;

    public kb2(Context context) {
        super(context);
        this.b = new Path();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.a != null) {
            canvas.save();
            canvas.clipPath(this.b);
            this.a.d(canvas);
            canvas.restore();
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        w0b w0bVar = new w0b(10);
        this.a = w0bVar;
        w0bVar.N = 100;
        w0bVar.I = false;
        w0bVar.L = true;
        w0bVar.G = false;
        w0bVar.J = true;
        w0bVar.H = true;
        w0bVar.r = (byte) 1;
        w0bVar.w = 0.98f;
        w0bVar.v = 0.98f;
        w0bVar.u = 0.98f;
        w0bVar.g = false;
        w0bVar.o = 0.0f;
        w0bVar.x = (short) 750;
        w0bVar.y = (short) 750;
        w0bVar.c();
        RectF rectF = ol.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
