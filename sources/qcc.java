// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class qcc extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ bs5 a;

    public qcc(bs5 bs5Var) {
        this.a = bs5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        bs5 bs5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, bs5Var.a, bs5Var.b, Shader.TileMode.CLAMP);
    }
}
