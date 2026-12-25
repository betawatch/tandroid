// default package

import android.graphics.Bitmap;
import android.view.PixelCopy;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class km implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ km(Object obj, Object obj2, byte b) {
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
                mu0 mu0Var = (mu0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                mu0Var.getClass();
                if (i == 0) {
                    float f = 0.0f;
                    for (int i2 = 0; i2 < 16; i2++) {
                        for (int i3 = 0; i3 < 4; i3++) {
                            f += cn.B(bitmap.getPixel(i2, i3));
                        }
                    }
                    float f2 = f / 64.0f;
                    bitmap.recycle();
                    if (Math.abs(f2 - mu0Var.r) >= 0.02f) {
                        mu0Var.r = f2;
                        mu0Var.checkSystemBarColors();
                        break;
                    }
                }
                break;
            default:
                ux6 ux6Var = (ux6) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                ux6Var.h = false;
                if (!ux6Var.i && i == 0) {
                    ux6Var.f = ux6Var.e;
                    ux6Var.e = bitmap2;
                    ux6Var.a.run();
                    break;
                }
                break;
        }
    }
}
