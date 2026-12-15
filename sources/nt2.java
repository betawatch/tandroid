// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class nt2 extends kt2 {
    public final ama d;
    public final ama e;

    public nt2() {
        super((byte) 0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.d = new ama(tileMode);
        this.e = new ama(tileMode);
    }

    @Override // u6d
    public final void H(Canvas canvas, i6d i6dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(i6dVar.k, i6dVar);
        Bitmap bitmap = i6dVar.h;
        ama amaVar = this.d;
        boolean c = f | amaVar.c(bitmap);
        Bitmap d = i6dVar.d();
        ama amaVar2 = this.e;
        boolean c2 = c | amaVar2.c(d);
        BitmapShader bitmapShader = amaVar.d;
        Matrix matrix = i6dVar.c;
        bitmapShader.setLocalMatrix(matrix);
        amaVar2.d.setLocalMatrix(matrix);
        if (c2 || paint.getShader() == null) {
            paint.setShader(new ComposeShader(amaVar.d, new ComposeShader(amaVar2.d, ((ama) this.b).d, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, i6dVar);
    }
}
