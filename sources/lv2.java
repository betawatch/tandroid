// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class lv2 extends kv2 {
    public final gva d;

    public lv2() {
        super((byte) 0);
        this.d = new gva(Shader.TileMode.CLAMP);
    }

    @Override // y2f
    public final void j0(Canvas canvas, m2f m2fVar) {
        Paint paint = (Paint) this.a;
        boolean r = r(m2fVar.c(), m2fVar);
        Bitmap a = m2fVar.a();
        gva gvaVar = this.d;
        boolean c = r | gvaVar.c(a);
        gvaVar.d.setLocalMatrix(m2fVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(gvaVar.d, ((gva) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, m2fVar);
    }
}
