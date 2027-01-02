// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o92 extends TextView {
    public hta a;
    private final Path b;

    public o92(Context context) {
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
        hta htaVar = new hta(10);
        this.a = htaVar;
        htaVar.N = 100;
        htaVar.I = false;
        htaVar.L = true;
        htaVar.G = false;
        htaVar.J = true;
        htaVar.H = true;
        htaVar.r = (byte) 1;
        htaVar.w = 0.98f;
        htaVar.v = 0.98f;
        htaVar.u = 0.98f;
        htaVar.g = false;
        htaVar.o = 0.0f;
        htaVar.x = (short) 750;
        htaVar.y = (short) 750;
        htaVar.c();
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
