// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class jt2 extends it2 {
    public final yna d;

    public jt2() {
        super((byte) 0);
        this.d = new yna(Shader.TileMode.CLAMP);
    }

    @Override // bad
    public final void D0(Canvas canvas, p9d p9dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(p9dVar.c(), p9dVar);
        Bitmap a = p9dVar.a();
        yna ynaVar = this.d;
        boolean c = f | ynaVar.c(a);
        ynaVar.d.setLocalMatrix(p9dVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ynaVar.d, ((yna) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, p9dVar);
    }
}
