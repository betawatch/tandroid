// default package

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ir2 extends gr2 {
    public int d;
    public boolean e;
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ir2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override // x4g
    public final void o0(Canvas canvas, l4g l4gVar) {
        switch (this.f) {
            case 0:
                u(canvas, l4gVar, l4gVar.b(), -16777216);
                break;
            default:
                u(canvas, l4gVar, l4gVar.e(), l4gVar.j);
                break;
        }
    }

    public final void u(Canvas canvas, l4g l4gVar, int i, int i2) {
        r(l4gVar.k, l4gVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((gga) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, l4gVar);
    }
}
