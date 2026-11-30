// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class e6c extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ rn5 a;

    public e6c(rn5 rn5Var) {
        this.a = rn5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        rn5 rn5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, rn5Var.a, rn5Var.b, Shader.TileMode.CLAMP);
    }
}
