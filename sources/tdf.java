// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class tdf extends kq2 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tdf(byte b) {
        super((byte) 3);
        this.d = b;
    }

    @Override // v4g
    public final void L(Canvas canvas, i4g i4gVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = i4gVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(i4gVar.a);
                canvas.save();
                canvas.concat(i4gVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, i4gVar.c(), i4gVar);
                break;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(i4gVar.b());
                paint2.setAlpha(i4gVar.a);
                canvas.drawRect(i4gVar.b, paint2);
                b(canvas, i4gVar.c(), i4gVar);
                break;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(i4gVar.j);
                paint3.setAlpha(i4gVar.a);
                canvas.drawRect(i4gVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(i4gVar.e());
                Bitmap bitmap = i4gVar.k;
                paint4.setAlpha(i4gVar.a);
                canvas.save();
                canvas.concat(i4gVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                break;
        }
    }
}
