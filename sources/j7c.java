// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class j7c extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ po5 a;

    public j7c(po5 po5Var) {
        this.a = po5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        po5 po5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, po5Var.a, po5Var.b, Shader.TileMode.CLAMP);
    }
}
