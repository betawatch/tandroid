// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rd2 extends TextView {
    public ndb a;
    private final Path b;

    public rd2(Context context) {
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
        ndb ndbVar = new ndb(10);
        this.a = ndbVar;
        ndbVar.N = 100;
        ndbVar.I = false;
        ndbVar.L = true;
        ndbVar.G = false;
        ndbVar.J = true;
        ndbVar.H = true;
        ndbVar.r = (byte) 1;
        ndbVar.w = 0.98f;
        ndbVar.v = 0.98f;
        ndbVar.u = 0.98f;
        ndbVar.g = false;
        ndbVar.o = 0.0f;
        ndbVar.x = (short) 750;
        ndbVar.y = (short) 750;
        ndbVar.c();
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
