// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Region;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
