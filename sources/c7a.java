// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class c7a extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final /* synthetic */ k7a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7a(k7a k7aVar, Context context) {
        super(context);
        this.d = k7aVar;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int p1 = p0c.p1(0.15f, p0c.u0(p0c.i6, this.d.c));
        Paint paint = this.c;
        paint.setColor(p1);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, width, height);
        Path path = this.a;
        Paint paint2 = wf9.T;
        wf9.h(rectF, bm.P, path);
        canvas.drawPath(this.a, paint);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int width = getWidth();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            k7a k7aVar = this.d;
            if (i5 >= k7aVar.getChildCount()) {
                setPivotX((width + i6) / 2.0f);
                return;
            } else {
                width = Math.min(width, k7aVar.getChildAt(i5).getLeft());
                i6 = Math.max(i6, k7aVar.getChildAt(i5).getRight());
                i5++;
            }
        }
    }
}
