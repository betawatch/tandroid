// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class jj9 extends View implements qrb {
    public final trb a;
    public final Paint b;
    public mk0 c;

    public jj9(Context context, trb trbVar) {
        super(context);
        this.b = new Paint();
        this.a = trbVar;
        updateColors();
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.wl));
    }

    public mk0 getRow() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, hl.M(6.0f), getMeasuredWidth(), hl.M(6.0f) + 1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), hl.M(6.0f) + 1);
    }

    @Override // qrb
    public final void updateColors() {
        this.b.setColor(xrb.v0(xrb.wl, this.a));
    }
}
