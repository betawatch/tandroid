// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class s09 {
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
    public final r45 h = new r45();
    public final float[] i = new float[7];
    public final int[] j = new int[3];
    public final RectF q = new RectF();
    public final wl8 r = new wl8(this, (byte) 3);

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
