// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class kdb extends dn7 {
    private final Path R;
    public final /* synthetic */ neb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kdb(neb nebVar, Activity activity, j63 j63Var, nn0 nn0Var) {
        super(activity, j63Var, nn0Var);
        this.S = nebVar;
        this.R = new Path();
    }

    @Override // dn7
    public final void a(rn0 rn0Var, Canvas canvas, RectF rectF, float f) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.R.rewind();
            this.R.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.R);
            canvas.translate(0.0f, 0.0f);
            rn0Var.b(canvas, true);
            canvas.restore();
        }
    }
}
