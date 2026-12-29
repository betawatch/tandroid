// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class c2f extends Drawable {
    public int a = ex7.d4;
    public final /* synthetic */ Paint b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e2f d;

    public c2f(e2f e2fVar, Paint paint, int i) {
        this.d = e2fVar;
        this.b = paint;
        this.c = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i = yle.A8;
        h2f h2fVar = this.d.r;
        String[] strArr = h2f.d2;
        int q1 = yle.q1(this.a / 255.0f, yle.u0(i, h2fVar.K0));
        Paint paint = this.b;
        paint.setColor(q1);
        Rect bounds = getBounds();
        int M = nm.M(8.0f);
        float f = bounds.left + M;
        float f2 = bounds.top + M;
        float f3 = bounds.right - M;
        float f4 = bounds.bottom - M;
        float f5 = this.c;
        canvas.drawRoundRect(f, f2, f3, f4, f5, f5, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        rect.set(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
