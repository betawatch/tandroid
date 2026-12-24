// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class tjc extends it2 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tjc(byte b) {
        super((byte) 2);
        this.d = b;
    }

    @Override // bad
    public final void D0(Canvas canvas, p9d p9dVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = p9dVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(p9dVar.a);
                canvas.save();
                canvas.concat(p9dVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, p9dVar.c(), p9dVar);
                break;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(p9dVar.b());
                paint2.setAlpha(p9dVar.a);
                canvas.drawRect(p9dVar.b, paint2);
                b(canvas, p9dVar.c(), p9dVar);
                break;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(p9dVar.j);
                paint3.setAlpha(p9dVar.a);
                canvas.drawRect(p9dVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(p9dVar.e());
                Bitmap bitmap = p9dVar.k;
                paint4.setAlpha(p9dVar.a);
                canvas.save();
                canvas.concat(p9dVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                break;
        }
    }
}
