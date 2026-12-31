// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qm0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final /* synthetic */ rm0 d;

    public qm0(rm0 rm0Var) {
        this.d = rm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        rm0 rm0Var = this.d;
        Paint paint = rm0Var.w;
        if (rm0Var.f == null) {
            rm0Var.f = new Bitmap[2];
            rm0Var.i = new Canvas[2];
        }
        int i = (int) (this.b / 15.0f);
        int i2 = 0;
        while (i2 < 2) {
            int i3 = (int) ((i2 == 0 ? rm0Var.s : this.c) / 15.0f);
            Bitmap bitmap2 = rm0Var.f[i2];
            if (bitmap2 != null && ((bitmap2.getHeight() != i3 || rm0Var.f[i2].getWidth() != i) && (bitmap = rm0Var.f[i2]) != null)) {
                bitmap.recycle();
                rm0Var.f[i2] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = rm0Var.f;
            if (bitmapArr[i2] == null) {
                try {
                    bitmapArr[i2] = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    rm0Var.i[i2] = new Canvas(rm0Var.f[i2]);
                    rm0Var.i[i2].scale(i / rm0Var.e[i2].getWidth(), i3 / rm0Var.e[i2].getHeight());
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = rm0Var.f;
            if (i2 == 1) {
                bitmapArr2[i2].eraseColor(ave.u0(ave.X5, rm0Var.y));
            } else {
                bitmapArr2[i2].eraseColor(0);
            }
            paint.setAlpha(ws7.d4);
            Utilities.stackBlurBitmap(rm0Var.e[i2], 15);
            Canvas canvas = rm0Var.i[i2];
            if (canvas != null) {
                canvas.drawBitmap(rm0Var.e[i2], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            } else {
                i2++;
            }
        }
        pm.h3(new mz(this, (byte) 14));
    }
}
