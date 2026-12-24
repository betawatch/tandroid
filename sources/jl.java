// default package

import android.graphics.Bitmap;
import android.view.PixelCopy;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
                vs0 vs0Var = (vs0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                vs0Var.getClass();
                if (i == 0) {
                    float f = 0.0f;
                    for (int i2 = 0; i2 < 16; i2++) {
                        for (int i3 = 0; i3 < 4; i3++) {
                            f += bm.B(bitmap.getPixel(i2, i3));
                        }
                    }
                    float f2 = f / 64.0f;
                    bitmap.recycle();
                    if (Math.abs(f2 - vs0Var.r) >= 0.02f) {
                        vs0Var.r = f2;
                        vs0Var.checkSystemBarColors();
                        break;
                    }
                }
                break;
            default:
                as6 as6Var = (as6) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                as6Var.h = false;
                if (!as6Var.i && i == 0) {
                    as6Var.f = as6Var.e;
                    as6Var.e = bitmap2;
                    as6Var.a.run();
                    break;
                }
                break;
        }
    }
}
