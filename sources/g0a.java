// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class g0a extends yz9 {
    public final Paint c0;

    public g0a(d1a d1aVar, Rect rect, int i) {
        super(d1aVar, rect, i);
        this.c0 = new Paint(1);
    }

    @Override // yz9
    public final int J() {
        Rect rect = this.b;
        return cm.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // yz9
    public final int L() {
        return cm.M(32.0f);
    }

    @Override // yz9
    public final void X(Canvas canvas) {
        d1a d1aVar = this.a;
        int i = d1aVar.C;
        int i2 = d1aVar.S;
        int i3 = i + i2 + d1aVar.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (cm.M(12.0f) - cm.M(1.0f)) / 2.0f;
        int u0 = j6c.u0(d1aVar.D() ? j6c.fl : j6c.el, d1aVar.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        RectF rectF = cm.P;
        rectF.set(f, M, i5 + f, cm.M(1.0f) + M);
        canvas.drawRoundRect(rectF, cm.M(0.5f), cm.M(0.5f), paint);
    }
}
