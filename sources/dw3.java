// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dw3 extends View {
    public boolean a;
    public final Paint b;
    public final h8c c;

    public dw3(Context context, h8c h8cVar) {
        super(context);
        this.b = new Paint();
        this.c = h8cVar;
        setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        h8c h8cVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(or2.f(0.2f, -16777216, l8c.u0(l8c.dh, h8cVar)));
        } else {
            paint.setColor(l8c.u0(l8c.X6, h8cVar));
        }
        canvas.drawLine(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getPaddingTop(), paint);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), getPaddingBottom() + getPaddingTop() + 1);
    }

    public void setForceDarkTheme(boolean z) {
        this.a = z;
    }
}
