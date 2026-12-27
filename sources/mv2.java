// default package

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class mv2 extends kv2 {
    public int d;
    public boolean e;
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mv2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override // y2f
    public final void j0(Canvas canvas, m2f m2fVar) {
        switch (this.f) {
            case 0:
                u(canvas, m2fVar, m2fVar.b(), -16777216);
                break;
            default:
                u(canvas, m2fVar, m2fVar.e(), m2fVar.j);
                break;
        }
    }

    public final void u(Canvas canvas, m2f m2fVar, int i, int i2) {
        r(m2fVar.k, m2fVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((gva) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, m2fVar);
    }
}
