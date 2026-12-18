// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class i89 {
    public Bitmap a;
    public Bitmap b;
    public int k;
    public int l;
    public int m;
    public int n;
    public boolean o;
    public float p;
    public final Paint c = new Paint(2);
    public final Paint d = new Paint(2);
    public final RectF e = new RectF();
    public final Matrix f = new Matrix();
    public final Matrix g = new Matrix();
    public final x95 h = new x95();
    public final float[] i = new float[7];
    public final int[] j = new int[3];
    public final RectF q = new RectF();
    public final kf8 r = new kf8(this, (byte) 9);

    public final void a(Canvas canvas, float f) {
        if (this.a == null || f <= 0.0f) {
            return;
        }
        float f2 = (-this.p) / 2.0f;
        float width = (r0.getWidth() - 0.5f) * this.p;
        float height = (this.a.getHeight() - 0.5f) * this.p;
        RectF rectF = this.e;
        rectF.set(f2, f2, width, height);
        int round = Math.round(Math.min(1.0f, f) * 255.0f);
        Paint paint = this.c;
        paint.setAlpha(round);
        canvas.drawBitmap(this.a, (Rect) null, rectF, paint);
    }
}
