// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class qu2 extends pu2 {
    public final yta d;

    public qu2() {
        super((byte) 0);
        this.d = new yta(Shader.TileMode.CLAMP);
    }

    @Override // chd
    public final void v(Canvas canvas, qgd qgdVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(qgdVar.c(), qgdVar);
        Bitmap a = qgdVar.a();
        yta ytaVar = this.d;
        boolean c = r | ytaVar.c(a);
        ytaVar.d.setLocalMatrix(qgdVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ytaVar.d, ((yta) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, qgdVar);
    }
}
