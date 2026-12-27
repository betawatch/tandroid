// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class r0a extends j0a {
    public final Paint c0;

    public r0a(n1a n1aVar, Rect rect, int i) {
        super(n1aVar, rect, i);
        this.c0 = new Paint(1);
    }

    @Override // j0a
    public final int J() {
        Rect rect = this.b;
        return an.M(12.0f) + rect.top + rect.bottom;
    }

    @Override // j0a
    public final int L() {
        return an.M(32.0f);
    }

    @Override // j0a
    public final void X(Canvas canvas) {
        n1a n1aVar = this.a;
        int i = n1aVar.C;
        int i2 = n1aVar.S;
        int i3 = i + i2 + n1aVar.T;
        Rect rect = this.b;
        int i4 = rect.left;
        int i5 = ((i3 - i4) - rect.right) / 2;
        float f = (((r1 - i5) / 2.0f) - i2) + i4;
        float M = (an.M(12.0f) - an.M(1.0f)) / 2.0f;
        int u0 = fqd.u0(n1aVar.D() ? fqd.fl : fqd.el, n1aVar.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        RectF rectF = an.P;
        rectF.set(f, M, i5 + f, an.M(1.0f) + M);
        canvas.drawRoundRect(rectF, an.M(0.5f), an.M(0.5f), paint);
    }
}
