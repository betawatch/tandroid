// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class itb extends tw7 {
    private final Path R;
    public final /* synthetic */ nub S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public itb(nub nubVar, Activity activity, ta3 ta3Var, po0 po0Var) {
        super(activity, ta3Var, po0Var);
        this.S = nubVar;
        this.R = new Path();
    }

    @Override // tw7
    public final void a(to0 to0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.R.rewind();
            this.R.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.R);
            canvas.translate(0.0f, 0.0f);
            to0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
