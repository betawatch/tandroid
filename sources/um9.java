// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class um9 extends View implements kvb {
    public final nvb a;
    public final Paint b;
    public ql0 c;

    public um9(Context context, nvb nvbVar) {
        super(context);
        this.b = new Paint();
        this.a = nvbVar;
        updateColors();
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.ul));
    }

    public ql0 getRow() {
        return this.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, ul.M(6.0f), getMeasuredWidth(), ul.M(6.0f) + 1, this.b);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(6.0f) + 1);
    }

    @Override // kvb
    public final void updateColors() {
        this.b.setColor(svb.w0(svb.ul, this.a));
    }
}
