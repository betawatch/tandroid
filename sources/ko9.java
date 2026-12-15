// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ko9 extends View implements oxb {
    public final rxb a;
    public final Paint b;
    public wl0 c;

    public ko9(Context context, rxb rxbVar) {
        super(context);
        this.b = new Paint();
        this.a = rxbVar;
        updateColors();
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.ol));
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

    @Override // oxb
    public final void updateColors() {
        this.b.setColor(vxb.u0(vxb.ol, this.a));
    }
}
