// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class jxe extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ cs5 a;

    public jxe(cs5 cs5Var) {
        this.a = cs5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        cs5 cs5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, cs5Var.a, cs5Var.b, Shader.TileMode.CLAMP);
    }
}
