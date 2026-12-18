// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class f0a extends yz9 {
    public final Paint c0;

    public f0a(d1a d1aVar, Rect rect, int i) {
        super(d1aVar, rect, i);
        this.c0 = new Paint(1);
    }

    @Override // yz9
    public final int J() {
        Rect rect = this.b;
        return le9.w(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // yz9
    public final int L() {
        Rect rect = this.b;
        return cm.M(32.0f) + rect.left + rect.right;
    }

    @Override // yz9
    public final void X(Canvas canvas) {
        d1a d1aVar = this.a;
        int u0 = j6c.u0(d1aVar.D() ? j6c.pl : j6c.ol, d1aVar.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        float f = -d1aVar.S;
        int i = d1aVar.C + d1aVar.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (d1aVar.s) {
            r2 = cm.U1(this.X ? 1.0f : 0.0f, this.W ? 1.0f : 0.0f, d1aVar.t);
        } else if (this.W) {
            r2 = 1.0f;
        }
        float U1 = cm.U1((-1.0f) - (this.R != null ? r8.b.bottom : 0), cm.M(6.0f), r2);
        canvas.drawRect(f, U1, f2, U1 + 1.0f, paint);
    }
}
