// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class r9e extends jv2 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r9e(byte b) {
        super((byte) 3);
        this.d = b;
    }

    @Override // j1f
    public final void i0(Canvas canvas, x0f x0fVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = x0fVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(x0fVar.a);
                canvas.save();
                canvas.concat(x0fVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, x0fVar.c(), x0fVar);
                break;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(x0fVar.b());
                paint2.setAlpha(x0fVar.a);
                canvas.drawRect(x0fVar.b, paint2);
                b(canvas, x0fVar.c(), x0fVar);
                break;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(x0fVar.j);
                paint3.setAlpha(x0fVar.a);
                canvas.drawRect(x0fVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(x0fVar.e());
                Bitmap bitmap = x0fVar.k;
                paint4.setAlpha(x0fVar.a);
                canvas.save();
                canvas.concat(x0fVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                break;
        }
    }
}
