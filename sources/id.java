// default package

import android.graphics.Canvas;
import android.graphics.Shader;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class id extends hd {
    public final gga n;

    public id() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new gga(Shader.TileMode.CLAMP);
    }

    @Override // x4g
    public final void o0(Canvas canvas, l4g l4gVar) {
        d(l4gVar);
        c("shaderGradient", this.n, l4gVar.a(), l4gVar.c, b(l4gVar));
        a(canvas, l4gVar);
    }
}
