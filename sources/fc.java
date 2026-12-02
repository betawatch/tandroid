// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class fc extends ec {
    public final dia n;

    public fc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new dia(Shader.TileMode.CLAMP);
    }

    @Override // f2d
    public final void F(Canvas canvas, t1d t1dVar) {
        boolean z;
        c(t1dVar);
        Bitmap a = t1dVar.a();
        Matrix matrix = t1dVar.c;
        boolean z2 = this.h;
        Matrix matrix2 = this.f;
        if (z2 && matrix2.equals(matrix)) {
            z = false;
        } else {
            z = true;
            this.h = true;
            matrix2.set(matrix);
        }
        b("shaderGradient", this.n, a, matrix, z);
        a(canvas, t1dVar);
    }
}
