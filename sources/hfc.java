// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class hfc extends zs2 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hfc(byte b) {
        super((byte) 2);
        this.d = b;
    }

    @Override // x4d
    public final void G(Canvas canvas, l4d l4dVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = l4dVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(l4dVar.a);
                canvas.save();
                canvas.concat(l4dVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, l4dVar.c(), l4dVar);
                break;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(l4dVar.b());
                paint2.setAlpha(l4dVar.a);
                canvas.drawRect(l4dVar.b, paint2);
                b(canvas, l4dVar.c(), l4dVar);
                break;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(l4dVar.j);
                paint3.setAlpha(l4dVar.a);
                canvas.drawRect(l4dVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(l4dVar.e());
                Bitmap bitmap = l4dVar.k;
                paint4.setAlpha(l4dVar.a);
                canvas.save();
                canvas.concat(l4dVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                break;
        }
    }
}
