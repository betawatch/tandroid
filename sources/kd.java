// default package

import android.graphics.Canvas;
import android.graphics.Shader;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class kd extends jd {
    public final ova n;

    public kd() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new ova(Shader.TileMode.CLAMP);
    }

    @Override // rjd
    public final void u0(Canvas canvas, fjd fjdVar) {
        d(fjdVar);
        c("shaderGradient", this.n, fjdVar.a(), fjdVar.c, b(fjdVar));
        a(canvas, fjdVar);
    }
}
