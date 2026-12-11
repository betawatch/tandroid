// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class fn9 extends View implements bwb {
    public final ewb a;
    public final Paint b;
    public wl0 c;

    public fn9(Context context, ewb ewbVar) {
        super(context);
        this.b = new Paint();
        this.a = ewbVar;
        updateColors();
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.ul));
    }

    public wl0 getRow() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, am.M(6.0f), getMeasuredWidth(), am.M(6.0f) + 1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(6.0f) + 1);
    }

    @Override // bwb
    public final void updateColors() {
        this.b.setColor(jwb.w0(jwb.ul, this.a));
    }
}
