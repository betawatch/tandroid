// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class mk9 extends View implements vsb {
    public final ysb a;
    public final Paint b;
    public xk0 c;

    public mk9(Context context, ysb ysbVar) {
        super(context);
        this.b = new Paint();
        this.a = ysbVar;
        updateColors();
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.wl));
    }

    public xk0 getRow() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, gl.M(6.0f), getMeasuredWidth(), gl.M(6.0f) + 1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(6.0f) + 1);
    }

    @Override // vsb
    public final void updateColors() {
        this.b.setColor(ctb.v0(ctb.wl, this.a));
    }
}
