// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fm0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final /* synthetic */ gm0 d;

    public fm0(gm0 gm0Var) {
        this.d = gm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        gm0 gm0Var = this.d;
        Paint paint = gm0Var.w;
        if (gm0Var.f == null) {
            gm0Var.f = new Bitmap[2];
            gm0Var.i = new Canvas[2];
        }
        int i = (int) (this.b / 15.0f);
        int i2 = 0;
        while (i2 < 2) {
            int i3 = (int) ((i2 == 0 ? gm0Var.s : this.c) / 15.0f);
            Bitmap bitmap2 = gm0Var.f[i2];
            if (bitmap2 != null && ((bitmap2.getHeight() != i3 || gm0Var.f[i2].getWidth() != i) && (bitmap = gm0Var.f[i2]) != null)) {
                bitmap.recycle();
                gm0Var.f[i2] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = gm0Var.f;
            if (bitmapArr[i2] == null) {
                try {
                    bitmapArr[i2] = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    gm0Var.i[i2] = new Canvas(gm0Var.f[i2]);
                    gm0Var.i[i2].scale(i / gm0Var.e[i2].getWidth(), i3 / gm0Var.e[i2].getHeight());
                } catch (Throwable th) {
                    bg4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = gm0Var.f;
            if (i2 == 1) {
                bitmapArr2[i2].eraseColor(cyb.u0(cyb.X5, gm0Var.y));
            } else {
                bitmapArr2[i2].eraseColor(0);
            }
            paint.setAlpha(rv7.d4);
            Utilities.stackBlurBitmap(gm0Var.e[i2], 15);
            Canvas canvas = gm0Var.i[i2];
            if (canvas != null) {
                canvas.drawBitmap(gm0Var.e[i2], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            } else {
                i2++;
            }
        }
        bm.f3(new uz(this, (byte) 13));
    }
}
