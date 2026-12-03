// default package

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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

    @Override // f2d
    public final void F(Canvas canvas, t1d t1dVar) {
        switch (this.f) {
            case 0:
                h(canvas, t1dVar, t1dVar.b(), -16777216);
                break;
            default:
                h(canvas, t1dVar, t1dVar.e(), t1dVar.j);
                break;
        }
    }

    public final void h(Canvas canvas, t1d t1dVar, int i, int i2) {
        f(t1dVar.k, t1dVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((dia) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, t1dVar);
    }
}
