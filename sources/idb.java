// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class idb extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final /* synthetic */ ldb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public idb(ldb ldbVar, Context context) {
        super(context);
        this.c = ldbVar;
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
        this.a.addRoundRect(rectF, gl.M(10.0f), gl.M(10.0f), Path.Direction.CW);
        jdb jdbVar = this.c.f;
        if (jdbVar != null) {
            jdbVar.setMaxWidth(getMeasuredWidth() - gl.M(32.0f));
        }
    }
}
