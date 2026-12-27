// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class q1a extends i1a {
    public final Paint c0;

    public q1a(m2a m2aVar, Rect rect, int i) {
        super(m2aVar, rect, i);
        this.c0 = new Paint(1);
    }

    @Override // i1a
    public final int J() {
        Rect rect = this.b;
        return an.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // i1a
    public final int L() {
        return an.M(32.0f);
    }

    @Override // i1a
    public final void X(Canvas canvas) {
        m2a m2aVar = this.a;
        int i = m2aVar.C;
        int i2 = m2aVar.S;
        int i3 = i + i2 + m2aVar.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (an.M(12.0f) - an.M(1.0f)) / 2.0f;
        int u0 = ord.u0(m2aVar.D() ? ord.fl : ord.el, m2aVar.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        RectF rectF = an.P;
        rectF.set(f, M, i5 + f, an.M(1.0f) + M);
        canvas.drawRoundRect(rectF, an.M(0.5f), an.M(0.5f), paint);
    }
}
