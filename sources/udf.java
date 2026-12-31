// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class udf extends gr2 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ udf(byte b) {
        super((byte) 3);
        this.d = b;
    }

    @Override // x4g
    public final void o0(Canvas canvas, l4g l4gVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = l4gVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(l4gVar.a);
                canvas.save();
                canvas.concat(l4gVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, l4gVar.c(), l4gVar);
                break;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(l4gVar.b());
                paint2.setAlpha(l4gVar.a);
                canvas.drawRect(l4gVar.b, paint2);
                b(canvas, l4gVar.c(), l4gVar);
                break;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(l4gVar.j);
                paint3.setAlpha(l4gVar.a);
                canvas.drawRect(l4gVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(l4gVar.e());
                Bitmap bitmap = l4gVar.k;
                paint4.setAlpha(l4gVar.a);
                canvas.save();
                canvas.concat(l4gVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                break;
        }
    }
}
