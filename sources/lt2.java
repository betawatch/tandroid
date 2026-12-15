// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class lt2 extends kt2 {
    public final xla d;

    public lt2() {
        super((byte) 0);
        this.d = new xla(Shader.TileMode.CLAMP);
    }

    @Override // q6d
    public final void H(Canvas canvas, e6d e6dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(e6dVar.c(), e6dVar);
        Bitmap a = e6dVar.a();
        xla xlaVar = this.d;
        boolean c = f | xlaVar.c(a);
        xlaVar.d.setLocalMatrix(e6dVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(xlaVar.d, ((xla) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, e6dVar);
    }
}
