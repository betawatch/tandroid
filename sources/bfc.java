// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class bfc extends ys2 {
    public final /* synthetic */ byte d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bfc(byte b) {
        super((byte) 2);
        this.d = b;
    }

    @Override // n4d
    public final void E(Canvas canvas, b4d b4dVar) {
        byte b = this.d;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bitmap a = b4dVar.a();
                Paint paint = (Paint) this.a;
                paint.setAlpha(b4dVar.a);
                canvas.save();
                canvas.concat(b4dVar.c);
                canvas.drawBitmap(a, 0.0f, 0.0f, paint);
                canvas.restore();
                b(canvas, b4dVar.c(), b4dVar);
                break;
            case 1:
                Paint paint2 = (Paint) obj;
                paint2.setColor(b4dVar.b());
                paint2.setAlpha(b4dVar.a);
                canvas.drawRect(b4dVar.b, paint2);
                b(canvas, b4dVar.c(), b4dVar);
                break;
            default:
                Paint paint3 = (Paint) obj;
                paint3.setColor(b4dVar.j);
                paint3.setAlpha(b4dVar.a);
                canvas.drawRect(b4dVar.b, paint3);
                Paint paint4 = (Paint) this.c;
                paint4.setShader(null);
                paint4.setColor(b4dVar.e());
                Bitmap bitmap = b4dVar.k;
                paint4.setAlpha(b4dVar.a);
                canvas.save();
                canvas.concat(b4dVar.d);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint4);
                canvas.restore();
                break;
        }
    }
}
