// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class mp9 extends View implements rle {
    public final ule a;
    public final Paint b;
    public nm0 c;

    public mp9(Context context, ule uleVar) {
        super(context);
        this.b = new Paint();
        this.a = uleVar;
        updateColors();
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.ol));
    }

    public nm0 getRow() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, nm.M(6.0f), getMeasuredWidth(), nm.M(6.0f) + 1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(6.0f) + 1);
    }

    @Override // rle
    public final void updateColors() {
        this.b.setColor(yle.u0(yle.ol, this.a));
    }
}
