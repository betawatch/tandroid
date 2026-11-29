// default package

import android.graphics.Bitmap;
import android.view.PixelCopy;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pl implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pl(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        switch (this.a) {
            case 0:
                boolean[] zArr = (boolean[]) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                zArr[0] = i == 0;
                countDownLatch.countDown();
                break;
            case 1:
                rs0 rs0Var = (rs0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                rs0Var.getClass();
                if (i == 0) {
                    float f = 0.0f;
                    for (int i2 = 0; i2 < 16; i2++) {
                        for (int i3 = 0; i3 < 4; i3++) {
                            f += hm.B(bitmap.getPixel(i2, i3));
                        }
                    }
                    float f2 = f / 64.0f;
                    bitmap.recycle();
                    if (Math.abs(f2 - rs0Var.r) >= 0.02f) {
                        rs0Var.r = f2;
                        rs0Var.checkSystemBarColors();
                        break;
                    }
                }
                break;
            default:
                jm6 jm6Var = (jm6) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                jm6Var.h = false;
                if (!jm6Var.i && i == 0) {
                    jm6Var.f = jm6Var.e;
                    jm6Var.e = bitmap2;
                    jm6Var.a.run();
                    break;
                }
                break;
        }
    }
}
