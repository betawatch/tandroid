// default package

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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

    @Override // s6d
    public final void H(Canvas canvas, g6d g6dVar) {
        switch (this.f) {
            case 0:
                h(canvas, g6dVar, g6dVar.b(), -16777216);
                break;
            default:
                h(canvas, g6dVar, g6dVar.e(), g6dVar.j);
                break;
        }
    }

    public final void h(Canvas canvas, g6d g6dVar, int i, int i2) {
        f(g6dVar.k, g6dVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((yla) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, g6dVar);
    }
}
