// default package

import android.graphics.Canvas;
import android.graphics.Shader;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class kd extends jd {
    public final gua n;

    public kd() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new gua(Shader.TileMode.CLAMP);
    }

    @Override // j1f
    public final void i0(Canvas canvas, x0f x0fVar) {
        d(x0fVar);
        c("shaderGradient", this.n, x0fVar.a(), x0fVar.c, b(x0fVar));
        a(canvas, x0fVar);
    }
}
