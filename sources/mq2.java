// default package

import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class mq2 extends kq2 {
    public int d;
    public boolean e;
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mq2(byte b) {
        super((byte) 0);
        this.f = b;
    }

    @Override // v4g
    public final void L(Canvas canvas, i4g i4gVar) {
        switch (this.f) {
            case 0:
                v(canvas, i4gVar, i4gVar.b(), -16777216);
                break;
            default:
                v(canvas, i4gVar, i4gVar.e(), i4gVar.j);
                break;
        }
    }

    public final void v(Canvas canvas, i4g i4gVar, int i, int i2) {
        s(i4gVar.k, i4gVar);
        Paint paint = (Paint) this.a;
        Shader shader = paint.getShader();
        BitmapShader bitmapShader = ((sba) this.b).d;
        if (shader != bitmapShader) {
            paint.setShader(bitmapShader);
        }
        if (!this.e || this.d != i2) {
            this.e = true;
            this.d = i2;
            paint.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.DST_OVER));
        }
        paint.setColor(i);
        c(canvas, i4gVar);
    }
}
