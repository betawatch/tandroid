// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class efc extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ ms5 a;

    public efc(ms5 ms5Var) {
        this.a = ms5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        ms5 ms5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, ms5Var.a, ms5Var.b, Shader.TileMode.CLAMP);
    }
}
