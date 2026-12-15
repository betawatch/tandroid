// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Region;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class li extends mf0 {
    final Path H;

    public li(Context context) {
        super(context);
        this.H = new Path();
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        this.H.rewind();
        this.H.addCircle(bm.M(54.0f), bm.M(53.0f), bm.M(14.0f), Path.Direction.CW);
        canvas.clipPath(this.H, Region.Op.DIFFERENCE);
        super.onDraw(canvas);
        canvas.restore();
    }
}
