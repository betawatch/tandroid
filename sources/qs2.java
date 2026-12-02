// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class qs2 extends ps2 {
    public final dia d;

    public qs2() {
        super((byte) 0);
        this.d = new dia(Shader.TileMode.CLAMP);
    }

    @Override // f2d
    public final void F(Canvas canvas, t1d t1dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(t1dVar.c(), t1dVar);
        Bitmap a = t1dVar.a();
        dia diaVar = this.d;
        boolean c = f | diaVar.c(a);
        diaVar.d.setLocalMatrix(t1dVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(diaVar.d, ((dia) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, t1dVar);
    }
}
