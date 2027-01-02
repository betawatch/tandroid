// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nm0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final /* synthetic */ om0 d;

    public nm0(om0 om0Var) {
        this.d = om0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        om0 om0Var = this.d;
        Paint paint = om0Var.w;
        if (om0Var.f == null) {
            om0Var.f = new Bitmap[2];
            om0Var.i = new Canvas[2];
        }
        int i = (int) (this.b / 15.0f);
        int i2 = 0;
        while (i2 < 2) {
            int i3 = (int) ((i2 == 0 ? om0Var.s : this.c) / 15.0f);
            Bitmap bitmap2 = om0Var.f[i2];
            if (bitmap2 != null && ((bitmap2.getHeight() != i3 || om0Var.f[i2].getWidth() != i) && (bitmap = om0Var.f[i2]) != null)) {
                bitmap.recycle();
                om0Var.f[i2] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = om0Var.f;
            if (bitmapArr[i2] == null) {
                try {
                    bitmapArr[i2] = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    om0Var.i[i2] = new Canvas(om0Var.f[i2]);
                    om0Var.i[i2].scale(i / om0Var.e[i2].getWidth(), i3 / om0Var.e[i2].getHeight());
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = om0Var.f;
            if (i2 == 1) {
                bitmapArr2[i2].eraseColor(eve.u0(eve.X5, om0Var.y));
            } else {
                bitmapArr2[i2].eraseColor(0);
            }
            paint.setAlpha(jq7.d4);
            Utilities.stackBlurBitmap(om0Var.e[i2], 15);
            Canvas canvas = om0Var.i[i2];
            if (canvas != null) {
                canvas.drawBitmap(om0Var.e[i2], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            } else {
                i2++;
            }
        }
        pm.h3(new lz(this, (byte) 14));
    }
}
