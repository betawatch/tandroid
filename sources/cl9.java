// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class cl9 extends View implements otb {
    public final rtb a;
    public final Paint b;
    public jl0 c;

    public cl9(Context context, rtb rtbVar) {
        super(context);
        this.b = new Paint();
        this.a = rtbVar;
        updateColors();
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.wl));
    }

    public jl0 getRow() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, ol.M(6.0f), getMeasuredWidth(), ol.M(6.0f) + 1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ol.M(6.0f) + 1);
    }

    @Override // otb
    public final void updateColors() {
        this.b.setColor(wtb.v0(wtb.wl, this.a));
    }
}
