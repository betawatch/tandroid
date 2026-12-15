// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class oo9 extends View implements xxb {
    public final ayb a;
    public final Paint b;
    public wl0 c;

    public oo9(Context context, ayb aybVar) {
        super(context);
        this.b = new Paint();
        this.a = aybVar;
        updateColors();
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.ol));
    }

    public wl0 getRow() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, bm.M(6.0f), getMeasuredWidth(), bm.M(6.0f) + 1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(6.0f) + 1);
    }

    @Override // xxb
    public final void updateColors() {
        this.b.setColor(eyb.u0(eyb.ol, this.a));
    }
}
