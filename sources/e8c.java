// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class e8c extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ kp5 a;

    public e8c(kp5 kp5Var) {
        this.a = kp5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        kp5 kp5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, kp5Var.a, kp5Var.b, Shader.TileMode.CLAMP);
    }
}
