// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class fcc extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ wr5 a;

    public fcc(wr5 wr5Var) {
        this.a = wr5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        wr5 wr5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, wr5Var.a, wr5Var.b, Shader.TileMode.CLAMP);
    }
}
