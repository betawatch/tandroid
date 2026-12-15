// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class mcc extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ yr5 a;

    public mcc(yr5 yr5Var) {
        this.a = yr5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        yr5 yr5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, yr5Var.a, yr5Var.b, Shader.TileMode.CLAMP);
    }
}
