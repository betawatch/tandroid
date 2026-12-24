// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class dnc extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ ay5 a;

    public dnc(ay5 ay5Var) {
        this.a = ay5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        ay5 ay5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, ay5Var.a, ay5Var.b, Shader.TileMode.CLAMP);
    }
}
