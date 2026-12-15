// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class lt2 extends kt2 {
    public final ula d;

    public lt2() {
        super((byte) 0);
        this.d = new ula(Shader.TileMode.CLAMP);
    }

    @Override // g6d
    public final void H(Canvas canvas, u5d u5dVar) {
        Paint paint = (Paint) this.a;
        boolean f = f(u5dVar.c(), u5dVar);
        Bitmap a = u5dVar.a();
        ula ulaVar = this.d;
        boolean c = f | ulaVar.c(a);
        ulaVar.d.setLocalMatrix(u5dVar.c);
        if (c || paint.getShader() == null) {
            paint.setShader(new ComposeShader(ulaVar.d, ((ula) this.b).d, PorterDuff.Mode.SRC_OVER));
        }
        c(canvas, u5dVar);
    }
}
