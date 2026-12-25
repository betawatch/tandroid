// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class m08 extends s79 implements a76 {
    private final Path b;
    public final Matrix c;

    public m08(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override // a76
    public final void e(y66 y66Var) {
        if (getAlpha() <= 0.0f || !(getBackground() instanceof ho0)) {
            return;
        }
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        Matrix matrix = this.c;
        matrix.setScale(scaleX, scaleY);
        ((ho0) getBackground()).m().transform(matrix, this.b);
        y66Var.a(this.b);
    }
}
