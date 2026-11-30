// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class up3 extends View {
    public boolean a;
    public final Paint b;
    public final trb c;

    public up3(Context context, trb trbVar) {
        super(context);
        this.b = new Paint();
        this.c = trbVar;
        setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        trb trbVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(fn2.f(0.2f, -16777216, xrb.v0(xrb.lh, trbVar)));
        } else {
            paint.setColor(xrb.v0(xrb.d7, trbVar));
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
