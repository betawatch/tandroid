// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class co7 extends eg8 implements rv5 {
    private final Path b;
    public final Matrix c;

    public co7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override // rv5
    public final void e(pv5 pv5Var) {
        if (getAlpha() <= 0.0f || !(getBackground() instanceof zm0)) {
            return;
        }
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        Matrix matrix = this.c;
        matrix.setScale(scaleX, scaleY);
        ((zm0) getBackground()).m().transform(matrix, this.b);
        pv5Var.a(this.b);
    }
}
