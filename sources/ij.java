// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Region;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ij extends vf0 {
    final Path K;

    public ij(Context context) {
        super(context);
        this.K = new Path();
    }

    @Override // vf0, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        this.K.rewind();
        this.K.addCircle(pm.M(54.0f), pm.M(53.0f), pm.M(14.0f), Path.Direction.CW);
        canvas.clipPath(this.K, Region.Op.DIFFERENCE);
        super.onDraw(canvas);
        canvas.restore();
    }
}
