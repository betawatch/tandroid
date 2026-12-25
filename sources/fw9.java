// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class fw9 extends View implements w6c {
    public final z6c a;
    public final Paint b;
    public mn0 c;

    public fw9(Context context, z6c z6cVar) {
        super(context);
        this.b = new Paint();
        this.a = z6cVar;
        updateColors();
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.ol));
    }

    public mn0 getRow() {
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

    @Override // w6c
    public final void updateColors() {
        this.b.setColor(d7c.u0(d7c.ol, this.a));
    }
}
