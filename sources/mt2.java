// default package

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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

    @Override // u6d
    public final void H(Canvas canvas, i6d i6dVar) {
        switch (this.f) {
            case 0:
                h(canvas, i6dVar, i6dVar.b(), -16777216);
                break;
            default:
                h(canvas, i6dVar, i6dVar.e(), i6dVar.j);
                break;
        }
    }

    public final void h(Canvas canvas, i6d i6dVar, int i, int i2) {
        f(i6dVar.k, i6dVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((ama) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, i6dVar);
    }
}
