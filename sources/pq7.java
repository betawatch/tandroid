// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pq7 extends yi8 implements tx5 {
    private final Path b;
    public final Matrix c;

    public pq7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override // tx5
    public final void e(rx5 rx5Var) {
        if (getAlpha() <= 0.0f || !(getBackground() instanceof cn0)) {
            return;
        }
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        Matrix matrix = this.c;
        matrix.setScale(scaleX, scaleY);
        ((cn0) getBackground()).m().transform(matrix, this.b);
        rx5Var.a(this.b);
    }
}
