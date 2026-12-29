// default package

import android.graphics.Canvas;
import android.graphics.Shader;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class gd extends fd {
    public final rma n;

    public gd() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new rma(Shader.TileMode.CLAMP);
    }

    @Override // exf
    public final void Z(Canvas canvas, rwf rwfVar) {
        d(rwfVar);
        c("shaderGradient", this.n, rwfVar.a(), rwfVar.c, b(rwfVar));
        a(canvas, rwfVar);
    }
}
