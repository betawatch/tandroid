// default package

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ng9(wg9 wg9Var, int i, byte b) {
        this.a = b;
        this.b = wg9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArr;
        switch (this.a) {
            case 0:
                wg9 wg9Var = this.b;
                int i = this.c;
                synchronized (wg9.class) {
                    if (wg9.Q9 != null) {
                        bArr = wg9.Q9;
                    } else {
                        float M = an.M(30.0f) / 4.0f;
                        int ceil = (int) Math.ceil(3.0f * r0);
                        int ceil2 = ((int) Math.ceil(M)) + ceil + 1;
                        int i2 = (ceil2 << 1) + 2;
                        Bitmap createBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
                        Paint paint = new Paint(1);
                        paint.setMaskFilter(new BlurMaskFilter(rw2.C(((an.M(24.0f) * 0.57735f) + 0.5f) / 4.0f, 0.5f, 0.57735f, 0.1f), BlurMaskFilter.Blur.NORMAL));
                        float f = ceil;
                        float f2 = i2 - ceil;
                        new Canvas(createBitmap).drawRoundRect(f, f, f2, f2, M, M, paint);
                        Bitmap extractAlpha = createBitmap.extractAlpha();
                        createBitmap.recycle();
                        int rowBytes = extractAlpha.getRowBytes();
                        byte[] bArr2 = new byte[rowBytes * i2];
                        byte[] bArr3 = new byte[i2 * i2];
                        extractAlpha.copyPixelsToBuffer(ByteBuffer.wrap(bArr2));
                        extractAlpha.recycle();
                        for (int i3 = 0; i3 < i2; i3++) {
                            System.arraycopy(bArr2, i3 * rowBytes, bArr3, i3 * i2, i2);
                        }
                        wg9.R9 = i2;
                        wg9.S9 = ceil;
                        wg9.T9 = ceil2;
                        wg9.Q9 = bArr3;
                        bArr = bArr3;
                    }
                }
                int i4 = wg9.R9;
                Bitmap createBitmap2 = Bitmap.createBitmap(i4, i4, Bitmap.Config.ARGB_8888);
                int[] iArr = new int[i4 * i4];
                wg9.s(iArr, bArr, i);
                createBitmap2.setPixels(iArr, 0, i4, 0, 0, i4, i4);
                createBitmap2.prepareToDraw();
                an.h3(new ug6((Object) wg9Var, (Object) createBitmap2, (Object) iArr, i, (byte) 23));
                return;
            case 1:
                this.b.F0(this.c);
                return;
            default:
                this.b.F0(this.c);
                return;
        }
    }
}
