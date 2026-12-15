// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mib extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final /* synthetic */ pib c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mib(pib pibVar, Context context) {
        super(context);
        this.c = pibVar;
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
        this.a.addRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), Path.Direction.CW);
        nib nibVar = this.c.f;
        if (nibVar != null) {
            nibVar.setMaxWidth(getMeasuredWidth() - bm.M(32.0f));
        }
    }
}
