// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class upc extends pu2 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ upc(byte b) {
        super((byte) 3);
        this.d = b;
    }

    @Override // chd
    public final void v(Canvas canvas, qgd qgdVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = qgdVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(qgdVar.a);
                canvas.save();
                canvas.concat(qgdVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, qgdVar.c(), qgdVar);
                break;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(qgdVar.b());
                paint2.setAlpha(qgdVar.a);
                canvas.drawRect(qgdVar.b, paint2);
                b(canvas, qgdVar.c(), qgdVar);
                break;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(qgdVar.j);
                paint3.setAlpha(qgdVar.a);
                canvas.drawRect(qgdVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(qgdVar.e());
                Bitmap bitmap = qgdVar.k;
                paint4.setAlpha(qgdVar.a);
                canvas.save();
                canvas.concat(qgdVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                break;
        }
    }
}
