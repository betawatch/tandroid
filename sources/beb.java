// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class beb extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final /* synthetic */ eeb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public beb(eeb eebVar, Context context) {
        super(context);
        this.c = eebVar;
        this.a = new Path();
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.a);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.rewind();
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        this.a.addRoundRect(rectF, ol.M(10.0f), ol.M(10.0f), Path.Direction.CW);
        ceb cebVar = this.c.f;
        if (cebVar != null) {
            cebVar.setMaxWidth(getMeasuredWidth() - ol.M(32.0f));
        }
    }
}
