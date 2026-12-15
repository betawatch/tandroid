// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class occ extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ zr5 a;

    public occ(zr5 zr5Var) {
        this.a = zr5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        zr5 zr5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, zr5Var.a, zr5Var.b, Shader.TileMode.CLAMP);
    }
}
