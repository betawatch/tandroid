// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class qtb extends xw7 {
    private final Path R;
    public final /* synthetic */ uub S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qtb(uub uubVar, Activity activity, ab3 ab3Var, so0 so0Var) {
        super(activity, ab3Var, so0Var);
        this.S = uubVar;
        this.R = new Path();
    }

    @Override // xw7
    public final void a(wo0 wo0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.R.rewind();
            this.R.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.R);
            canvas.translate(0.0f, 0.0f);
            wo0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
