// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class kd extends hd {
    public final sba n;
    public final sba r;

    public kd() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new sba(tileMode);
        this.r = new sba(tileMode);
    }

    @Override // v4g
    public final void L(Canvas canvas, i4g i4gVar) {
        d(i4gVar);
        boolean b = b(i4gVar);
        Bitmap bitmap = i4gVar.h;
        Matrix matrix = i4gVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, i4gVar.d(), matrix, b);
        a(canvas, i4gVar);
    }
}
