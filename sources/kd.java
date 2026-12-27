// default package

import android.graphics.Canvas;
import android.graphics.Shader;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class kd extends jd {
    public final gva n;

    public kd() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new gva(Shader.TileMode.CLAMP);
    }

    @Override // y2f
    public final void j0(Canvas canvas, m2f m2fVar) {
        d(m2fVar);
        c("shaderGradient", this.n, m2fVar.a(), m2fVar.c, b(m2fVar));
        a(canvas, m2fVar);
    }
}
