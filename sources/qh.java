// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Region;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class qh extends ne0 {
    final Path H;

    public qh(Context context) {
        super(context);
        this.H = new Path();
    }

    @Override // ne0, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        this.H.rewind();
        this.H.addCircle(gl.M(54.0f), gl.M(53.0f), gl.M(14.0f), Path.Direction.CW);
        canvas.clipPath(this.H, Region.Op.DIFFERENCE);
        super.onDraw(canvas);
        canvas.restore();
    }
}
