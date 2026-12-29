// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class m0f extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ es5 a;

    public m0f(es5 es5Var) {
        this.a = es5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        es5 es5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, es5Var.a, es5Var.b, Shader.TileMode.CLAMP);
    }
}
