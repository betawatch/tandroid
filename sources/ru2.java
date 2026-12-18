// default package

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ru2 extends pu2 {
    public int d;
    public boolean e;
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ru2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    public final void u(Canvas canvas, qgd qgdVar, int i, int i2) {
        r(qgdVar.k, qgdVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((yta) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, qgdVar);
    }

    @Override // chd
    public final void v(Canvas canvas, qgd qgdVar) {
        switch (this.f) {
            case 0:
                u(canvas, qgdVar, qgdVar.b(), -16777216);
                break;
            default:
                u(canvas, qgdVar, qgdVar.e(), qgdVar.j);
                break;
        }
    }
}
