// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class hc extends ec {
    public final kja n;
    public final kja r;

    public hc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new kja(tileMode);
        this.r = new kja(tileMode);
    }

    @Override // v3d
    public final void D(Canvas canvas, j3d j3dVar) {
        d(j3dVar);
        boolean b = b(j3dVar);
        Bitmap bitmap = j3dVar.h;
        Matrix matrix = j3dVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, j3dVar.d(), matrix, b);
        a(canvas, j3dVar);
    }
}
