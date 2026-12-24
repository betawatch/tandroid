// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class fx9 extends View implements e8c {
    public final h8c a;
    public final Paint b;
    public nn0 c;

    public fx9(Context context, h8c h8cVar) {
        super(context);
        this.b = new Paint();
        this.a = h8cVar;
        updateColors();
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.ol));
    }

    public nn0 getRow() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, cn.M(6.0f), getMeasuredWidth(), cn.M(6.0f) + 1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(6.0f) + 1);
    }

    @Override // e8c
    public final void updateColors() {
        this.b.setColor(l8c.u0(l8c.ol, this.a));
    }
}
