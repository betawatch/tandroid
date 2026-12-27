// default package

import android.graphics.Bitmap;
import android.view.PixelCopy;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class im implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ im(Object obj, Object obj2, byte b) {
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
                iu0 iu0Var = (iu0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                iu0Var.getClass();
                if (i == 0) {
                    float f = 0.0f;
                    for (int i2 = 0; i2 < 16; i2++) {
                        for (int i3 = 0; i3 < 4; i3++) {
                            f += an.B(bitmap.getPixel(i2, i3));
                        }
                    }
                    float f2 = f / 64.0f;
                    bitmap.recycle();
                    if (Math.abs(f2 - iu0Var.r) >= 0.02f) {
                        iu0Var.r = f2;
                        iu0Var.checkSystemBarColors();
                        break;
                    }
                }
                break;
            default:
                vx6 vx6Var = (vx6) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                vx6Var.h = false;
                if (!vx6Var.i && i == 0) {
                    vx6Var.f = vx6Var.e;
                    vx6Var.e = bitmap2;
                    vx6Var.a.run();
                    break;
                }
                break;
        }
    }
}
