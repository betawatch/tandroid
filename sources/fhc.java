// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class fhc extends kt2 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fhc(byte b) {
        super((byte) 2);
        this.d = b;
    }

    @Override // u6d
    public final void H(Canvas canvas, i6d i6dVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = i6dVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(i6dVar.a);
                canvas.save();
                canvas.concat(i6dVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, i6dVar.c(), i6dVar);
                break;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(i6dVar.b());
                paint2.setAlpha(i6dVar.a);
                canvas.drawRect(i6dVar.b, paint2);
                b(canvas, i6dVar.c(), i6dVar);
                break;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(i6dVar.j);
                paint3.setAlpha(i6dVar.a);
                canvas.drawRect(i6dVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(i6dVar.e());
                Bitmap bitmap = i6dVar.k;
                paint4.setAlpha(i6dVar.a);
                canvas.save();
                canvas.concat(i6dVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                break;
        }
    }
}
