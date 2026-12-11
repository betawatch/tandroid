// default package

import android.graphics.Canvas;
import android.graphics.Shader;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class hc extends gc {
    public final kka n;

    public hc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new kka(Shader.TileMode.CLAMP);
    }

    @Override // n4d
    public final void E(Canvas canvas, b4d b4dVar) {
        d(b4dVar);
        c("shaderGradient", this.n, b4dVar.a(), b4dVar.c, b(b4dVar));
        a(canvas, b4dVar);
    }
}
