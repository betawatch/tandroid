// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
