// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class s9c extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ rp5 a;

    public s9c(rp5 rp5Var) {
        this.a = rp5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        rp5 rp5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, rp5Var.a, rp5Var.b, Shader.TileMode.CLAMP);
    }
}
