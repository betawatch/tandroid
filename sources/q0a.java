// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q0a extends j0a {
    public final Paint c0;

    public q0a(n1a n1aVar, Rect rect, int i) {
        super(n1aVar, rect, i);
        this.c0 = new Paint(1);
    }

    @Override // j0a
    public final int J() {
        Rect rect = this.b;
        return dd9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // j0a
    public final int L() {
        Rect rect = this.b;
        return an.M(32.0f) + rect.left + rect.right;
    }

    @Override // j0a
    public final void X(Canvas canvas) {
        n1a n1aVar = this.a;
        int u0 = fqd.u0(n1aVar.D() ? fqd.pl : fqd.ol, n1aVar.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        float f = -n1aVar.S;
        int i = n1aVar.C + n1aVar.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (n1aVar.s) {
            r2 = an.V1(this.X ? 1.0f : 0.0f, this.W ? 1.0f : 0.0f, n1aVar.t);
        } else if (this.W) {
            r2 = 1.0f;
        }
        float V1 = an.V1((-1.0f) - (this.R != null ? r8.b.bottom : 0), an.M(6.0f), r2);
        canvas.drawRect(f, V1, f2, V1 + 1.0f, paint);
    }
}
