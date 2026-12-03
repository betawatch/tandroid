// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
