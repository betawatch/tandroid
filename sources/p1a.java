// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class p1a extends i1a {
    public final Paint c0;

    public p1a(m2a m2aVar, Rect rect, int i) {
        super(m2aVar, rect, i);
        this.c0 = new Paint(1);
    }

    @Override // i1a
    public final int J() {
        Rect rect = this.b;
        return de9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // i1a
    public final int L() {
        Rect rect = this.b;
        return an.M(32.0f) + rect.left + rect.right;
    }

    @Override // i1a
    public final void X(Canvas canvas) {
        m2a m2aVar = this.a;
        int u0 = ord.u0(m2aVar.D() ? ord.pl : ord.ol, m2aVar.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        float f = -m2aVar.S;
        int i = m2aVar.C + m2aVar.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (m2aVar.s) {
            r2 = an.V1(this.X ? 1.0f : 0.0f, this.W ? 1.0f : 0.0f, m2aVar.t);
        } else if (this.W) {
            r2 = 1.0f;
        }
        float V1 = an.V1((-1.0f) - (this.R != null ? r8.b.bottom : 0), an.M(6.0f), r2);
        canvas.drawRect(f, V1, f2, V1 + 1.0f, paint);
    }
}
