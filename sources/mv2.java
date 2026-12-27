// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class mv2 extends jv2 {
    public final gua d;
    public final gua e;

    public mv2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new gua(tileMode);
        this.e = new gua(tileMode);
    }

    @Override // j1f
    public final void i0(Canvas canvas, x0f x0fVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(x0fVar.k, x0fVar);
        Bitmap bitmap = x0fVar.h;
        gua guaVar = this.d;
        boolean c = r | guaVar.c(bitmap);
        Bitmap d = x0fVar.d();
        gua guaVar2 = this.e;
        boolean c2 = c | guaVar2.c(d);
        BitmapShader bitmapShader = guaVar.d;
        Matrix matrix = x0fVar.c;
        bitmapShader.setLocalMatrix(matrix);
        guaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(guaVar.d, new ComposeShader(guaVar2.d, ((gua) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, x0fVar);
    }
}
