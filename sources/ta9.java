// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.os.Build;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ta9 {
    public static final int[][] c = {new int[]{0, 64}, new int[]{66, 32}, new int[]{100, 16}};
    public final rn a;
    public Bitmap b;

    public ta9(int i, TLRPC.Document document) {
        this.a = rn.l(i, 13, document);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        if (r0 == null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap a() {
        Bitmap.Config config;
        Bitmap bitmap = this.b;
        if (bitmap != null) {
            return bitmap;
        }
        in inVar = this.a.k;
        Bitmap m = inVar == null ? null : inVar.m();
        if (m != null && !m.isRecycled()) {
            if (Build.VERSION.SDK_INT >= 26) {
                Bitmap.Config config2 = m.getConfig();
                config = Bitmap.Config.HARDWARE;
                if (config2 == config) {
                    m = m.copy(Bitmap.Config.ARGB_8888, false);
                }
            }
            Bitmap createBitmap = Bitmap.createBitmap(j38.C1, 64, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint(2);
            paint.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            Rect rect = new Rect(0, 0, m.getWidth(), m.getHeight());
            Rect rect2 = new Rect();
            for (int i = 0; i < 3; i++) {
                int[] iArr = c[i];
                int i2 = iArr[0];
                int i3 = iArr[1];
                rect2.set(i2, 0, i2 + i3, i3);
                canvas.drawBitmap(m, rect, rect2, paint);
                int i4 = iArr[0];
                int i5 = iArr[1];
                m = Bitmap.createBitmap(createBitmap, i4, 0, i5, i5);
                int i6 = iArr[1];
                rect.set(0, 0, i6, i6);
                paint.setColorFilter(null);
            }
            this.b = createBitmap;
            return createBitmap;
        }
        return null;
    }
}
