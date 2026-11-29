// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class h5c extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ in5 a;

    public h5c(in5 in5Var) {
        this.a = in5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        in5 in5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, in5Var.a, in5Var.b, Shader.TileMode.CLAMP);
    }
}
