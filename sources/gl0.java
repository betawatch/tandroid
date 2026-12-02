// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class gl0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final /* synthetic */ hl0 d;

    public gl0(hl0 hl0Var) {
        this.d = hl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        hl0 hl0Var = this.d;
        Paint paint = hl0Var.w;
        if (hl0Var.f == null) {
            hl0Var.f = new Bitmap[2];
            hl0Var.i = new Canvas[2];
        }
        int i = (int) (this.b / 15.0f);
        int i2 = 0;
        while (i2 < 2) {
            int i3 = (int) ((i2 == 0 ? hl0Var.s : this.c) / 15.0f);
            Bitmap bitmap2 = hl0Var.f[i2];
            if (bitmap2 != null && ((bitmap2.getHeight() != i3 || hl0Var.f[i2].getWidth() != i) && (bitmap = hl0Var.f[i2]) != null)) {
                bitmap.recycle();
                hl0Var.f[i2] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = hl0Var.f;
            if (bitmapArr[i2] == null) {
                try {
                    bitmapArr[i2] = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    hl0Var.i[i2] = new Canvas(hl0Var.f[i2]);
                    hl0Var.i[i2].scale(i / hl0Var.e[i2].getWidth(), i3 / hl0Var.e[i2].getHeight());
                } catch (Throwable th) {
                    zd4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = hl0Var.f;
            if (i2 == 1) {
                bitmapArr2[i2].eraseColor(etb.v0(etb.d6, hl0Var.y));
            } else {
                bitmapArr2[i2].eraseColor(0);
            }
            paint.setAlpha(or7.d4);
            Utilities.stackBlurBitmap(hl0Var.e[i2], 15);
            Canvas canvas = hl0Var.i[i2];
            if (canvas != null) {
                canvas.drawBitmap(hl0Var.e[i2], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            } else {
                i2++;
            }
        }
        gl.d3(new rz(this, (byte) 12));
    }
}
