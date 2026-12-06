// default package

import android.graphics.Canvas;
import android.graphics.Shader;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class hc extends gc {
    public final vja n;

    public hc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new vja(Shader.TileMode.CLAMP);
    }

    @Override // c4d
    public final void B(Canvas canvas, q3d q3dVar) {
        d(q3dVar);
        c("shaderGradient", this.n, q3dVar.a(), q3dVar.c, b(q3dVar));
        a(canvas, q3dVar);
    }
}
