// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ot5 implements Runnable {
    public final File a;
    public final byte b;
    public final nt5 c;
    public final /* synthetic */ pt5 d;

    /* JADX WARN: Multi-variable type inference failed */
    public ot5(pt5 pt5Var, int i, File file, nt5 nt5Var) {
        this.d = pt5Var;
        this.b = i;
        this.a = file;
        this.c = nt5Var;
    }

    public final void a() {
        this.d.s.b(new pj5(this, uf4.s(null, this.c.a), (byte) 12));
    }

    @Override // java.lang.Runnable
    public final void run() {
        int min;
        Bitmap createScaledBitmap;
        File file = this.a;
        nt5 nt5Var = this.c;
        try {
            String str = "q_" + nt5Var.a.dc_id + "_" + nt5Var.a.id;
            File file2 = new File(uf4.A(4), str.concat(".jpg"));
            try {
                if (file2.exists() || !file.exists()) {
                    a();
                    return;
                }
                if (nt5Var.e) {
                    Point point = bm.q;
                    min = Math.max(point.x, point.y);
                } else {
                    Point point2 = bm.q;
                    min = Math.min(ov7.J2, Math.min(point2.x, point2.y) / 4);
                }
                byte b = this.b;
                Bitmap bitmap = null;
                if (b == 0) {
                    float f = min;
                    bitmap = pt5.H(file.toString(), null, f, f, false);
                } else {
                    if (b == 2) {
                        bitmap = nga.q(nt5Var.e ? 2 : 1, file.toString());
                    } else if (b == 3) {
                        String lowerCase = file.toString().toLowerCase();
                        if (lowerCase.endsWith("mp4")) {
                            bitmap = nga.q(nt5Var.e ? 2 : 1, file.toString());
                        } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                            float f2 = min;
                            bitmap = pt5.H(lowerCase, null, f2, f2, false);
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
                bitmap.compress(Bitmap.CompressFormat.JPEG, nt5Var.e ? 83 : 60, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                bm.f3(new j25((Object) this, (Object) str, (Object) new ArrayList(nt5Var.c), (Object) new BitmapDrawable(bitmap), (Object) new ArrayList(nt5Var.d), (byte) 9));
            } catch (Throwable th) {
                th = th;
                zf4.g(th, true);
                a();
            }
        } catch (Throwable th2) {
            th = th2;
            zf4.g(th, true);
            a();
        }
    }
}
