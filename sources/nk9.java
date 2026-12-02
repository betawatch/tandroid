// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class nk9 extends View implements xsb {
    public final atb a;
    public final Paint b;
    public xk0 c;

    public nk9(Context context, atb atbVar) {
        super(context);
        this.b = new Paint();
        this.a = atbVar;
        updateColors();
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.wl));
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

    @Override // xsb
    public final void updateColors() {
        this.b.setColor(etb.v0(etb.wl, this.a));
    }
}
