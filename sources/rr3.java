// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rr3 extends View {
    public boolean a;
    public final Paint b;
    public final nz8 c;

    public rr3(Context context, nz8 nz8Var) {
        super(context);
        this.b = new Paint();
        this.c = nz8Var;
        setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        nz8 nz8Var = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(vo2.f(0.2f, -16777216, nwb.w0(nwb.jh, nz8Var)));
        } else {
            paint.setColor(nwb.w0(nwb.d7, nz8Var));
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
