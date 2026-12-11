// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class mac extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ br5 a;

    public mac(br5 br5Var) {
        this.a = br5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        br5 br5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, br5Var.a, br5Var.b, Shader.TileMode.CLAMP);
    }
}
