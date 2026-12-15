// default package

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class mt2 extends kt2 {
    public int d;
    public boolean e;
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mt2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override // q6d
    public final void H(Canvas canvas, e6d e6dVar) {
        switch (this.f) {
            case 0:
                h(canvas, e6dVar, e6dVar.b(), -16777216);
                break;
            default:
                h(canvas, e6dVar, e6dVar.e(), e6dVar.j);
                break;
        }
    }

    public final void h(Canvas canvas, e6d e6dVar, int i, int i2) {
        f(e6dVar.k, e6dVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((xla) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, e6dVar);
    }
}
