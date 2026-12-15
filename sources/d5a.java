// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class d5a extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final /* synthetic */ l5a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5a(l5a l5aVar, Context context) {
        super(context);
        this.d = l5aVar;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int p1 = cyb.p1(0.15f, cyb.u0(cyb.i6, this.d.c));
        Paint paint = this.c;
        paint.setColor(p1);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, width, height);
        Path path = this.a;
        Paint paint2 = yd9.T;
        yd9.h(rectF, bm.P, path);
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
            l5a l5aVar = this.d;
            if (i5 >= l5aVar.getChildCount()) {
                setPivotX((width + i6) / 2.0f);
                return;
            } else {
                width = Math.min(width, l5aVar.getChildAt(i5).getLeft());
                i6 = Math.max(i6, l5aVar.getChildAt(i5).getRight());
                i5++;
            }
        }
    }
}
