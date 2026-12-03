// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ss2 extends ps2 {
    public final cia d;
    public final cia e;

    public ss2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new cia(tileMode);
        this.e = new cia(tileMode);
    }

    @Override // e2d
    public final void F(Canvas canvas, s1d s1dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(s1dVar.k, s1dVar);
        Bitmap bitmap = s1dVar.h;
        cia ciaVar = this.d;
        boolean c = f | ciaVar.c(bitmap);
        Bitmap d = s1dVar.d();
        cia ciaVar2 = this.e;
        boolean c2 = c | ciaVar2.c(d);
        BitmapShader bitmapShader = ciaVar.d;
        Matrix matrix = s1dVar.c;
        bitmapShader.setLocalMatrix(matrix);
        ciaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ciaVar.d, new ComposeShader(ciaVar2.d, ((cia) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, s1dVar);
    }
}
