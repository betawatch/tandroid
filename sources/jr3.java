// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class jr3 extends View {
    public boolean a;
    public final Paint b;
    public final stb c;

    public jr3(Context context, stb stbVar) {
        super(context);
        this.b = new Paint();
        this.c = stbVar;
        setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        stb stbVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(mo2.f(0.2f, -16777216, wtb.v0(wtb.lh, stbVar)));
        } else {
            paint.setColor(wtb.v0(wtb.d7, stbVar));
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
