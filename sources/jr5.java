// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jr5 implements Runnable {
    public final File a;
    public final byte b;
    public final ir5 c;
    public final /* synthetic */ kr5 d;

    /* JADX WARN: Multi-variable type inference failed */
    public jr5(kr5 kr5Var, int i, File file, ir5 ir5Var) {
        this.d = kr5Var;
        this.b = i;
        this.a = file;
        this.c = ir5Var;
    }

    public final void a() {
        this.d.s.b(new oh5(this, ze4.s(null, this.c.a), (byte) 10));
    }

    @Override // java.lang.Runnable
    public final void run() {
        int min;
        Bitmap createScaledBitmap;
        File file = this.a;
        ir5 ir5Var = this.c;
        try {
            String str = "q_" + ir5Var.a.dc_id + "_" + ir5Var.a.id;
            File file2 = new File(ze4.A(4), str.concat(".jpg"));
            try {
                if (file2.exists() || !file.exists()) {
                    a();
                    return;
                }
                if (ir5Var.e) {
                    Point point = pl.q;
                    min = Math.max(point.x, point.y);
                } else {
                    Point point2 = pl.q;
                    min = Math.min(rt7.J2, Math.min(point2.x, point2.y) / 4);
                }
                byte b = this.b;
                Bitmap bitmap = null;
                if (b == 0) {
                    float f = min;
                    bitmap = kr5.H(file.toString(), null, f, f, false);
                } else {
                    if (b == 2) {
                        bitmap = kea.q(ir5Var.e ? 2 : 1, file.toString());
                    } else if (b == 3) {
                        String lowerCase = file.toString().toLowerCase();
                        if (lowerCase.endsWith("mp4")) {
                            bitmap = kea.q(ir5Var.e ? 2 : 1, file.toString());
                        } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                            float f2 = min;
                            bitmap = kr5.H(lowerCase, null, f2, f2, false);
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
                bitmap.compress(Bitmap.CompressFormat.JPEG, ir5Var.e ? 83 : 60, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                pl.e3(new l05((Object) this, (Object) str, (Object) new ArrayList(ir5Var.c), (Object) new BitmapDrawable(bitmap), (Object) new ArrayList(ir5Var.d), (byte) 9));
            } catch (Throwable th) {
                th = th;
                ef4.g(th, true);
                a();
            }
        } catch (Throwable th2) {
            th = th2;
            ef4.g(th, true);
            a();
        }
    }
}
