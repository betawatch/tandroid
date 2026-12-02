// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
