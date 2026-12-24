// default package

import android.graphics.Bitmap;
import android.view.PixelCopy;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                nu0 nu0Var = (nu0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                nu0Var.getClass();
                if (i == 0) {
                    float f = 0.0f;
                    for (int i2 = 0; i2 < 16; i2++) {
                        for (int i3 = 0; i3 < 4; i3++) {
                            f += cn.B(bitmap.getPixel(i2, i3));
                        }
                    }
                    float f2 = f / 64.0f;
                    bitmap.recycle();
                    if (Math.abs(f2 - nu0Var.r) >= 0.02f) {
                        nu0Var.r = f2;
                        nu0Var.checkSystemBarColors();
                        break;
                    }
                }
                break;
            default:
                cy6 cy6Var = (cy6) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                cy6Var.h = false;
                if (!cy6Var.i && i == 0) {
                    cy6Var.f = cy6Var.e;
                    cy6Var.e = bitmap2;
                    cy6Var.a.run();
                    break;
                }
                break;
        }
    }
}
