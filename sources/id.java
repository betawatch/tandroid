// default package

import android.graphics.Canvas;
import android.graphics.Shader;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class id extends hd {
    public final sba n;

    public id() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new sba(Shader.TileMode.CLAMP);
    }

    @Override // v4g
    public final void L(Canvas canvas, i4g i4gVar) {
        d(i4gVar);
        c("shaderGradient", this.n, i4gVar.a(), i4gVar.c, b(i4gVar));
        a(canvas, i4gVar);
    }
}
