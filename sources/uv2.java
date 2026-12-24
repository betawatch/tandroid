// default package

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class uv2 extends sv2 {
    public int d;
    public boolean e;
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uv2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    public final void u(Canvas canvas, fjd fjdVar, int i, int i2) {
        r(fjdVar.k, fjdVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((ova) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, fjdVar);
    }

    @Override // rjd
    public final void u0(Canvas canvas, fjd fjdVar) {
        switch (this.f) {
            case 0:
                u(canvas, fjdVar, fjdVar.b(), -16777216);
                break;
            default:
                u(canvas, fjdVar, fjdVar.e(), fjdVar.j);
                break;
        }
    }
}
