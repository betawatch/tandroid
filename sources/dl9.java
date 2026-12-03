// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class dl9 extends View implements ptb {
    public final stb a;
    public final Paint b;
    public kl0 c;

    public dl9(Context context, stb stbVar) {
        super(context);
        this.b = new Paint();
        this.a = stbVar;
        updateColors();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.wl));
    }

    public kl0 getRow() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, pl.M(6.0f), getMeasuredWidth(), pl.M(6.0f) + 1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(6.0f) + 1);
    }

    @Override // ptb
    public final void updateColors() {
        this.b.setColor(wtb.v0(wtb.wl, this.a));
    }
}
