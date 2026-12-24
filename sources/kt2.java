// default package

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class kt2 extends it2 {
    public int d;
    public boolean e;
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kt2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override // bad
    public final void D0(Canvas canvas, p9d p9dVar) {
        switch (this.f) {
            case 0:
                h(canvas, p9dVar, p9dVar.b(), -16777216);
                break;
            default:
                h(canvas, p9dVar, p9dVar.e(), p9dVar.j);
                break;
        }
    }

    public final void h(Canvas canvas, p9d p9dVar, int i, int i2) {
        f(p9dVar.k, p9dVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((yna) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, p9dVar);
    }
}
