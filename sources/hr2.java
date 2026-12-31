// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class hr2 extends gr2 {
    public final gga d;

    public hr2() {
        super((byte) 0);
        this.d = new gga(Shader.TileMode.CLAMP);
    }

    @Override // x4g
    public final void o0(Canvas canvas, l4g l4gVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(l4gVar.c(), l4gVar);
        Bitmap a = l4gVar.a();
        gga ggaVar = this.d;
        boolean c = r | ggaVar.c(a);
        ggaVar.d.setLocalMatrix(l4gVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ggaVar.d, ((gga) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, l4gVar);
    }
}
