// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class nt2 extends kt2 {
    public final xla d;
    public final xla e;

    public nt2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new xla(tileMode);
        this.e = new xla(tileMode);
    }

    @Override // q6d
    public final void H(Canvas canvas, e6d e6dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(e6dVar.k, e6dVar);
        Bitmap bitmap = e6dVar.h;
        xla xlaVar = this.d;
        boolean c = f | xlaVar.c(bitmap);
        Bitmap d = e6dVar.d();
        xla xlaVar2 = this.e;
        boolean c2 = c | xlaVar2.c(d);
        BitmapShader bitmapShader = xlaVar.d;
        Matrix matrix = e6dVar.c;
        bitmapShader.setLocalMatrix(matrix);
        xlaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(xlaVar.d, new ComposeShader(xlaVar2.d, ((xla) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, e6dVar);
    }
}
