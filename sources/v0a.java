// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class v0a extends o0a {
    public final Paint c0;

    public v0a(s1a s1aVar, Rect rect, int i) {
        super(s1aVar, rect, i);
        this.c0 = new Paint(1);
    }

    @Override // o0a
    public final int J() {
        Rect rect = this.b;
        return hd9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override // o0a
    public final int L() {
        Rect rect = this.b;
        return cn.M(32.0f) + rect.left + rect.right;
    }

    @Override // o0a
    public final void X(Canvas canvas) {
        s1a s1aVar = this.a;
        int u0 = d7c.u0(s1aVar.D() ? d7c.pl : d7c.ol, s1aVar.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        float f = -s1aVar.S;
        int i = s1aVar.C + s1aVar.T;
        Rect rect = this.b;
        float f2 = (i - rect.left) - rect.right;
        if (s1aVar.s) {
            r2 = cn.V1(this.X ? 1.0f : 0.0f, this.W ? 1.0f : 0.0f, s1aVar.t);
        } else if (this.W) {
            r2 = 1.0f;
        }
        float V1 = cn.V1((-1.0f) - (this.R != null ? r8.b.bottom : 0), cn.M(6.0f), r2);
        canvas.drawRect(f, V1, f2, V1 + 1.0f, paint);
    }
}
