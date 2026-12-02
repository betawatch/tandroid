// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class jdb extends FrameLayout {
    private final Path a;
    public final RectF b;
    public final /* synthetic */ mdb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jdb(mdb mdbVar, Context context) {
        super(context);
        this.c = mdbVar;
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
        kdb kdbVar = this.c.f;
        if (kdbVar != null) {
            kdbVar.setMaxWidth(getMeasuredWidth() - gl.M(32.0f));
        }
    }
}
