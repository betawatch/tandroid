// default package

import android.graphics.Canvas;
import android.graphics.Shader;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
