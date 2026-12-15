// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class es3 extends View {
    public boolean a;
    public final Paint b;
    public final f09 c;

    public es3(Context context, f09 f09Var) {
        super(context);
        this.b = new Paint();
        this.c = f09Var;
        setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        f09 f09Var = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(hp2.f(0.2f, -16777216, vxb.u0(vxb.dh, f09Var)));
        } else {
            paint.setColor(vxb.u0(vxb.X6, f09Var));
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
