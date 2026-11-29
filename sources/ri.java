// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Region;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ri extends df0 {
    final Path H;

    public ri(Context context) {
        super(context);
        this.H = new Path();
    }

    @Override // df0, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        this.H.rewind();
        this.H.addCircle(hm.L(54.0f), hm.L(53.0f), hm.L(14.0f), Path.Direction.CW);
        canvas.clipPath(this.H, Region.Op.DIFFERENCE);
        super.onDraw(canvas);
        canvas.restore();
    }
}
