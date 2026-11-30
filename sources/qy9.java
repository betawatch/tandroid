// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qy9 extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final /* synthetic */ zy9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy9(zy9 zy9Var, Context context) {
        super(context);
        this.d = zy9Var;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int p1 = pqb.p1(0.15f, pqb.v0(pqb.o6, this.d.c));
        Paint paint = this.c;
        paint.setColor(p1);
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, width, height);
        Path path = this.a;
        Paint paint2 = f79.S;
        f79.h(rectF, gl.P, path);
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
            zy9 zy9Var = this.d;
            if (i5 >= zy9Var.getChildCount()) {
                setPivotX((width + i6) / 2.0f);
                return;
            } else {
                width = Math.min(width, zy9Var.getChildAt(i5).getLeft());
                i6 = Math.max(i6, zy9Var.getChildAt(i5).getRight());
                i5++;
            }
        }
    }
}
