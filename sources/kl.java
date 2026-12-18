// default package

import android.graphics.Bitmap;
import android.view.PixelCopy;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kl implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kl(Object obj, Object obj2, byte b) {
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
                nt0 nt0Var = (nt0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                nt0Var.getClass();
                if (i == 0) {
                    float f = 0.0f;
                    for (int i2 = 0; i2 < 16; i2++) {
                        for (int i3 = 0; i3 < 4; i3++) {
                            f += cm.B(bitmap.getPixel(i2, i3));
                        }
                    }
                    float f2 = f / 64.0f;
                    bitmap.recycle();
                    if (Math.abs(f2 - nt0Var.r) >= 0.02f) {
                        nt0Var.r = f2;
                        nt0Var.checkSystemBarColors();
                        break;
                    }
                }
                break;
            default:
                rw6 rw6Var = (rw6) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                rw6Var.h = false;
                if (!rw6Var.i && i == 0) {
                    rw6Var.f = rw6Var.e;
                    rw6Var.e = bitmap2;
                    rw6Var.a.run();
                    break;
                }
                break;
        }
    }
}
