// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class sac extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ cr5 a;

    public sac(cr5 cr5Var) {
        this.a = cr5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        cr5 cr5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, cr5Var.a, cr5Var.b, Shader.TileMode.CLAMP);
    }
}
