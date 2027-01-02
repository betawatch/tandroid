// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lsa extends jsa {
    public final Paint c;
    public final Matrix d;
    public final RadialGradient e;
    public final int f;
    public final int g;
    public final int h;

    public lsa(qwc qwcVar) {
        this.a = qwcVar.name;
        this.b = uci.a(qwcVar);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Matrix();
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, pm.M(200.0f), new int[]{qwcVar.center_color | (-16777216), qwcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.e = radialGradient;
        paint.setShader(radialGradient);
        this.g = qwcVar.text_color | (-16777216);
        int i = qwcVar.pattern_color;
        this.h = i | (-16777216);
        this.f = im2.f(0.25f, qwcVar.edge_color | (-16777216), i | (-16777216));
    }
}
