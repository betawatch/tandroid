// default package

import android.graphics.Bitmap;
import android.view.PixelCopy;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jl implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jl(Object obj, Object obj2, byte b) {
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
                zs0 zs0Var = (zs0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                zs0Var.getClass();
                if (i == 0) {
                    float f = 0.0f;
                    for (int i2 = 0; i2 < 16; i2++) {
                        for (int i3 = 0; i3 < 4; i3++) {
                            f += bm.B(bitmap.getPixel(i2, i3));
                        }
                    }
                    float f2 = f / 64.0f;
                    bitmap.recycle();
                    if (Math.abs(f2 - zs0Var.r) >= 0.02f) {
                        zs0Var.r = f2;
                        zs0Var.checkSystemBarColors();
                        break;
                    }
                }
                break;
            default:
                ar6 ar6Var = (ar6) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                ar6Var.h = false;
                if (!ar6Var.i && i == 0) {
                    ar6Var.f = ar6Var.e;
                    ar6Var.e = bitmap2;
                    ar6Var.a.run();
                    break;
                }
                break;
        }
    }
}
