// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ugc extends kt2 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ugc(byte b) {
        super((byte) 2);
        this.d = b;
    }

    @Override // g6d
    public final void H(Canvas canvas, u5d u5dVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = u5dVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(u5dVar.a);
                canvas.save();
                canvas.concat(u5dVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, u5dVar.c(), u5dVar);
                break;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(u5dVar.b());
                paint2.setAlpha(u5dVar.a);
                canvas.drawRect(u5dVar.b, paint2);
                b(canvas, u5dVar.c(), u5dVar);
                break;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(u5dVar.j);
                paint3.setAlpha(u5dVar.a);
                canvas.drawRect(u5dVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(u5dVar.e());
                Bitmap bitmap = u5dVar.k;
                paint4.setAlpha(u5dVar.a);
                canvas.save();
                canvas.concat(u5dVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                break;
        }
    }
}
