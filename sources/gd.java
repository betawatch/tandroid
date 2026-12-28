// default package

import android.graphics.Canvas;
import android.graphics.Shader;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class gd extends fd {
    public final wka n;

    public gd() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new wka(Shader.TileMode.CLAMP);
    }

    @Override // jtf
    public final void a0(Canvas canvas, xsf xsfVar) {
        d(xsfVar);
        c("shaderGradient", this.n, xsfVar.a(), xsfVar.c, b(xsfVar));
        a(canvas, xsfVar);
    }
}
