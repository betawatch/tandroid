// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cp5 implements Runnable {
    public final File a;
    public final byte b;
    public final bp5 c;
    public final /* synthetic */ dp5 d;

    /* JADX WARN: Multi-variable type inference failed */
    public cp5(dp5 dp5Var, int i, File file, bp5 bp5Var) {
        this.d = dp5Var;
        this.b = i;
        this.a = file;
        this.c = bp5Var;
    }

    public final void a() {
        this.d.s.c(new hi5(this, ad4.r(null, this.c.a), (byte) 9));
    }

    @Override // java.lang.Runnable
    public final void run() {
        int min;
        Bitmap createScaledBitmap;
        File file = this.a;
        bp5 bp5Var = this.c;
        try {
            String str = "q_" + bp5Var.a.dc_id + "_" + bp5Var.a.id;
            File file2 = new File(ad4.z(4), str.concat(".jpg"));
            try {
                if (file2.exists() || !file.exists()) {
                    a();
                    return;
                }
                if (bp5Var.e) {
                    Point point = hm.q;
                    min = Math.max(point.x, point.y);
                } else {
                    Point point2 = hm.q;
                    min = Math.min(op7.J2, Math.min(point2.x, point2.y) / 4);
                }
                byte b = this.b;
                Bitmap bitmap = null;
                if (b == 0) {
                    float f = min;
                    bitmap = dp5.G(file.toString(), null, f, f, false);
                } else {
                    if (b == 2) {
                        bitmap = jaa.q(bp5Var.e ? 2 : 1, file.toString());
                    } else if (b == 3) {
                        String lowerCase = file.toString().toLowerCase();
                        if (lowerCase.endsWith("mp4")) {
                            bitmap = jaa.q(bp5Var.e ? 2 : 1, file.toString());
                        } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                            float f2 = min;
                            bitmap = dp5.G(lowerCase, null, f2, f2, false);
                        }
                    }
                }
                if (bitmap == null) {
                    a();
                    return;
                }
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (width == 0 || height == 0) {
                    a();
                    return;
                }
                float f3 = width;
                float f4 = min;
                float f5 = height;
                float min2 = Math.min(f3 / f4, f5 / f4);
                if (min2 > 1.0f && (createScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (f3 / min2), (int) (f5 / min2), true)) != bitmap) {
                    bitmap.recycle();
                    bitmap = createScaledBitmap;
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                bitmap.compress(Bitmap.CompressFormat.JPEG, bp5Var.e ? 83 : 60, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                hm.c3(new my4((Object) this, (Object) str, (Object) new ArrayList(bp5Var.c), (Object) new BitmapDrawable(bitmap), (Object) new ArrayList(bp5Var.d), (byte) 9));
            } catch (Throwable th) {
                th = th;
                fd4.g(th, true);
                a();
            }
        } catch (Throwable th2) {
            th = th2;
            fd4.g(th, true);
            a();
        }
    }
}
