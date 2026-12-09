// default package

import android.graphics.Canvas;
import android.graphics.Shader;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ic extends hc {
    public final qka n;

    public ic() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new qka(Shader.TileMode.CLAMP);
    }

    @Override // x4d
    public final void G(Canvas canvas, l4d l4dVar) {
        d(l4dVar);
        c("shaderGradient", this.n, l4dVar.a(), l4dVar.c, b(l4dVar));
        a(canvas, l4dVar);
    }
}
