// default package

import android.graphics.Canvas;
import android.graphics.Shader;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class ic extends hc {
    public final yna n;

    public ic() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new yna(Shader.TileMode.CLAMP);
    }

    @Override // bad
    public final void D0(Canvas canvas, p9d p9dVar) {
        d(p9dVar);
        c("shaderGradient", this.n, p9dVar.a(), p9dVar.c, b(p9dVar));
        a(canvas, p9dVar);
    }
}
