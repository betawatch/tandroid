// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class oq3 extends View {
    public boolean a;
    public final Paint b;
    public final wqb c;

    public oq3(Context context, wqb wqbVar) {
        super(context);
        this.b = new Paint();
        this.c = wqbVar;
        setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        wqb wqbVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(co2.f(0.2f, -16777216, brb.v0(brb.lh, wqbVar)));
        } else {
            paint.setColor(brb.v0(brb.d7, wqbVar));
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
