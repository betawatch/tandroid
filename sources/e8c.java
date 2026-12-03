// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class e8c extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ jp5 a;

    public e8c(jp5 jp5Var) {
        this.a = jp5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        jp5 jp5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, jp5Var.a, jp5Var.b, Shader.TileMode.CLAMP);
    }
}
