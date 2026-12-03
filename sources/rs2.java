// default package

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class rs2 extends ps2 {
    public int d;
    public boolean e;
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rs2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override // e2d
    public final void F(Canvas canvas, s1d s1dVar) {
        switch (this.f) {
            case 0:
                h(canvas, s1dVar, s1dVar.b(), -16777216);
                break;
            default:
                h(canvas, s1dVar, s1dVar.e(), s1dVar.j);
                break;
        }
    }

    public final void h(Canvas canvas, s1d s1dVar, int i, int i2) {
        f(s1dVar.k, s1dVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((cia) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, s1dVar);
    }
}
