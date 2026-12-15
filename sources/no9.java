// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class no9 extends View implements vxb {
    public final yxb a;
    public final Paint b;
    public wl0 c;

    public no9(Context context, yxb yxbVar) {
        super(context);
        this.b = new Paint();
        this.a = yxbVar;
        updateColors();
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.ol));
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

    @Override // vxb
    public final void updateColors() {
        this.b.setColor(cyb.u0(cyb.ol, this.a));
    }
}
