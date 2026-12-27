// default package

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class lv2 extends jv2 {
    public int d;
    public boolean e;
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lv2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override // j1f
    public final void i0(Canvas canvas, x0f x0fVar) {
        switch (this.f) {
            case 0:
                u(canvas, x0fVar, x0fVar.b(), -16777216);
                break;
            default:
                u(canvas, x0fVar, x0fVar.e(), x0fVar.j);
                break;
        }
    }

    public final void u(Canvas canvas, x0f x0fVar, int i, int i2) {
        r(x0fVar.k, x0fVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((gua) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, x0fVar);
    }
}
