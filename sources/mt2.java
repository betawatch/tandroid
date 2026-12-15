// default package

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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

    @Override // g6d
    public final void H(Canvas canvas, u5d u5dVar) {
        switch (this.f) {
            case 0:
                h(canvas, u5dVar, u5dVar.b(), -16777216);
                break;
            default:
                h(canvas, u5dVar, u5dVar.e(), u5dVar.j);
                break;
        }
    }

    public final void h(Canvas canvas, u5d u5dVar, int i, int i2) {
        f(u5dVar.k, u5dVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((ula) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, u5dVar);
    }
}
