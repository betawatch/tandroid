// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class lt2 extends kt2 {
    public final yla d;

    public lt2() {
        super((byte) 0);
        this.d = new yla(Shader.TileMode.CLAMP);
    }

    @Override // s6d
    public final void H(Canvas canvas, g6d g6dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(g6dVar.c(), g6dVar);
        Bitmap a = g6dVar.a();
        yla ylaVar = this.d;
        boolean c = f | ylaVar.c(a);
        ylaVar.d.setLocalMatrix(g6dVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ylaVar.d, ((yla) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, g6dVar);
    }
}
