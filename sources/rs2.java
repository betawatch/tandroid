// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class rs2 extends qs2 {
    public final dia d;

    public rs2() {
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
