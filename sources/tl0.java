// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class tl0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final /* synthetic */ ul0 d;

    public tl0(ul0 ul0Var) {
        this.d = ul0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        ul0 ul0Var = this.d;
        Paint paint = ul0Var.w;
        if (ul0Var.f == null) {
            ul0Var.f = new Bitmap[2];
            ul0Var.i = new Canvas[2];
        }
        int i = (int) (this.b / 15.0f);
        int i2 = 0;
        while (i2 < 2) {
            int i3 = (int) ((i2 == 0 ? ul0Var.s : this.c) / 15.0f);
            Bitmap bitmap2 = ul0Var.f[i2];
            if (bitmap2 != null && ((bitmap2.getHeight() != i3 || ul0Var.f[i2].getWidth() != i) && (bitmap = ul0Var.f[i2]) != null)) {
                bitmap.recycle();
                ul0Var.f[i2] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = ul0Var.f;
            if (bitmapArr[i2] == null) {
                try {
                    bitmapArr[i2] = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    ul0Var.i[i2] = new Canvas(ul0Var.f[i2]);
                    ul0Var.i[i2].scale(i / ul0Var.e[i2].getWidth(), i3 / ul0Var.e[i2].getHeight());
                } catch (Throwable th) {
                    ve4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = ul0Var.f;
            if (i2 == 1) {
                bitmapArr2[i2].eraseColor(wtb.v0(wtb.d6, ul0Var.y));
            } else {
                bitmapArr2[i2].eraseColor(0);
            }
            paint.setAlpha(es7.d4);
            Utilities.stackBlurBitmap(ul0Var.e[i2], 15);
            Canvas canvas = ul0Var.i[i2];
            if (canvas != null) {
                canvas.drawBitmap(ul0Var.e[i2], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            } else {
                i2++;
            }
        }
        pl.e3(new f00(this, (byte) 12));
    }
}
