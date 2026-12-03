// default package

import android.graphics.Canvas;
import android.graphics.Shader;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class fc extends ec {
    public final dia n;

    public fc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new dia(Shader.TileMode.CLAMP);
    }

    @Override // f2d
    public final void F(Canvas canvas, t1d t1dVar) {
        d(t1dVar);
        c("shaderGradient", this.n, t1dVar.a(), t1dVar.c, b(t1dVar));
        a(canvas, t1dVar);
    }
}
