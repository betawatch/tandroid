// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class dl9 extends View implements ptb {
    public final stb a;
    public final Paint b;
    public jl0 c;

    public dl9(Context context, stb stbVar) {
        super(context);
        this.b = new Paint();
        this.a = stbVar;
        updateColors();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.wl));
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

    @Override // ptb
    public final void updateColors() {
        this.b.setColor(xtb.v0(xtb.wl, this.a));
    }
}
