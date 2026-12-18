// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class nv9 extends View implements c6c {
    public final f6c a;
    public final Paint b;
    public mm0 c;

    public nv9(Context context, f6c f6cVar) {
        super(context);
        this.b = new Paint();
        this.a = f6cVar;
        updateColors();
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.ol));
    }

    public mm0 getRow() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, cm.M(6.0f), getMeasuredWidth(), cm.M(6.0f) + 1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(6.0f) + 1);
    }

    @Override // c6c
    public final void updateColors() {
        this.b.setColor(j6c.u0(j6c.ol, this.a));
    }
}
