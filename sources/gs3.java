// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gs3 extends View {
    public boolean a;
    public final Paint b;
    public final k09 c;

    public gs3(Context context, k09 k09Var) {
        super(context);
        this.b = new Paint();
        this.c = k09Var;
        setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        k09 k09Var = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(hp2.f(0.2f, -16777216, cyb.u0(cyb.dh, k09Var)));
        } else {
            paint.setColor(cyb.u0(cyb.X6, k09Var));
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
