// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Region;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lj extends vg0 {
    final Path K;

    public lj(Context context) {
        super(context);
        this.K = new Path();
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        this.K.rewind();
        this.K.addCircle(an.M(54.0f), an.M(53.0f), an.M(14.0f), Path.Direction.CW);
        canvas.clipPath(this.K, Region.Op.DIFFERENCE);
        super.onDraw(canvas);
        canvas.restore();
    }
}
