// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hs3 extends View {
    public boolean a;
    public final Paint b;
    public final n09 c;

    public hs3(Context context, n09 n09Var) {
        super(context);
        this.b = new Paint();
        this.c = n09Var;
        setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        n09 n09Var = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(hp2.f(0.2f, -16777216, gyb.u0(gyb.dh, n09Var)));
        } else {
            paint.setColor(gyb.u0(gyb.X6, n09Var));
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
