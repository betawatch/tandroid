// default package

import android.graphics.Bitmap;
import android.view.PixelCopy;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ok implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ok(Object obj, Object obj2, byte b) {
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
                cs0 cs0Var = (cs0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                cs0Var.getClass();
                if (i == 0) {
                    float f = 0.0f;
                    for (int i2 = 0; i2 < 16; i2++) {
                        for (int i3 = 0; i3 < 4; i3++) {
                            f += gl.B(bitmap.getPixel(i2, i3));
                        }
                    }
                    float f2 = f / 64.0f;
                    bitmap.recycle();
                    if (Math.abs(f2 - cs0Var.r) >= 0.02f) {
                        cs0Var.r = f2;
                        cs0Var.checkSystemBarColors();
                        break;
                    }
                }
                break;
            default:
                pn6 pn6Var = (pn6) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                pn6Var.h = false;
                if (!pn6Var.i && i == 0) {
                    pn6Var.f = pn6Var.e;
                    pn6Var.e = bitmap2;
                    pn6Var.a.run();
                    break;
                }
                break;
        }
    }
}
