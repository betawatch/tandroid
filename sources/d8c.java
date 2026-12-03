// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class d8c extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ ip5 a;

    public d8c(ip5 ip5Var) {
        this.a = ip5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        ip5 ip5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, ip5Var.a, ip5Var.b, Shader.TileMode.CLAMP);
    }
}
