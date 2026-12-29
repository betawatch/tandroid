// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class o5f extends ws2 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o5f(byte b) {
        super((byte) 3);
        this.d = b;
    }

    @Override // exf
    public final void Z(Canvas canvas, rwf rwfVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = rwfVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(rwfVar.a);
                canvas.save();
                canvas.concat(rwfVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, rwfVar.c(), rwfVar);
                break;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(rwfVar.b());
                paint2.setAlpha(rwfVar.a);
                canvas.drawRect(rwfVar.b, paint2);
                b(canvas, rwfVar.c(), rwfVar);
                break;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(rwfVar.j);
                paint3.setAlpha(rwfVar.a);
                canvas.drawRect(rwfVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(rwfVar.e());
                Bitmap bitmap = rwfVar.k;
                paint4.setAlpha(rwfVar.a);
                canvas.save();
                canvas.concat(rwfVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                break;
        }
    }
}
