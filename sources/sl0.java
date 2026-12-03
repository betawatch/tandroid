// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sl0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final /* synthetic */ tl0 d;

    public sl0(tl0 tl0Var) {
        this.d = tl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        tl0 tl0Var = this.d;
        Paint paint = tl0Var.w;
        if (tl0Var.f == null) {
            tl0Var.f = new Bitmap[2];
            tl0Var.i = new Canvas[2];
        }
        int i = (int) (this.b / 15.0f);
        int i2 = 0;
        while (i2 < 2) {
            int i3 = (int) ((i2 == 0 ? tl0Var.s : this.c) / 15.0f);
            Bitmap bitmap2 = tl0Var.f[i2];
            if (bitmap2 != null && ((bitmap2.getHeight() != i3 || tl0Var.f[i2].getWidth() != i) && (bitmap = tl0Var.f[i2]) != null)) {
                bitmap.recycle();
                tl0Var.f[i2] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = tl0Var.f;
            if (bitmapArr[i2] == null) {
                try {
                    bitmapArr[i2] = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    tl0Var.i[i2] = new Canvas(tl0Var.f[i2]);
                    tl0Var.i[i2].scale(i / tl0Var.e[i2].getWidth(), i3 / tl0Var.e[i2].getHeight());
                } catch (Throwable th) {
                    ue4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = tl0Var.f;
            if (i2 == 1) {
                bitmapArr2[i2].eraseColor(wtb.v0(wtb.d6, tl0Var.y));
            } else {
                bitmapArr2[i2].eraseColor(0);
            }
            paint.setAlpha(ds7.d4);
            Utilities.stackBlurBitmap(tl0Var.e[i2], 15);
            Canvas canvas = tl0Var.i[i2];
            if (canvas != null) {
                canvas.drawBitmap(tl0Var.e[i2], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            } else {
                i2++;
            }
        }
        ol.d3(new e00(this, (byte) 12));
    }
}
