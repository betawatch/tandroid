// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ir3 extends View {
    public boolean a;
    public final Paint b;
    public final rtb c;

    public ir3(Context context, rtb rtbVar) {
        super(context);
        this.b = new Paint();
        this.c = rtbVar;
        setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        rtb rtbVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(lo2.f(0.2f, -16777216, wtb.v0(wtb.lh, rtbVar)));
        } else {
            paint.setColor(wtb.v0(wtb.d7, rtbVar));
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
