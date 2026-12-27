// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class kv2 extends jv2 {
    public final gua d;

    public kv2() {
        super((byte) 0);
        this.d = new gua(Shader.TileMode.CLAMP);
    }

    @Override // j1f
    public final void i0(Canvas canvas, x0f x0fVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(x0fVar.c(), x0fVar);
        Bitmap a = x0fVar.a();
        gua guaVar = this.d;
        boolean c = r | guaVar.c(a);
        guaVar.d.setLocalMatrix(x0fVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(guaVar.d, ((gua) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, x0fVar);
    }
}
