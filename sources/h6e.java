// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class h6e extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ rx5 a;

    public h6e(rx5 rx5Var) {
        this.a = rx5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        rx5 rx5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, rx5Var.a, rx5Var.b, Shader.TileMode.CLAMP);
    }
}
