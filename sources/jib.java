// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jib extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final /* synthetic */ mib c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jib(mib mibVar, Context context) {
        super(context);
        this.c = mibVar;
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
        kib kibVar = this.c.f;
        if (kibVar != null) {
            kibVar.setMaxWidth(getMeasuredWidth() - bm.M(32.0f));
        }
    }
}
