// default package

import android.graphics.Canvas;
import android.graphics.Shader;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class ic extends hc {
    public final xla n;

    public ic() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new xla(Shader.TileMode.CLAMP);
    }

    @Override // q6d
    public final void H(Canvas canvas, e6d e6dVar) {
        d(e6dVar);
        c("shaderGradient", this.n, e6dVar.a(), e6dVar.c, b(e6dVar));
        a(canvas, e6dVar);
    }
}
