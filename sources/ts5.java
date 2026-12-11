// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ts5 implements Runnable {
    public final File a;
    public final byte b;
    public final ss5 c;
    public final /* synthetic */ us5 d;

    /* JADX WARN: Multi-variable type inference failed */
    public ts5(us5 us5Var, int i, File file, ss5 ss5Var) {
        this.d = us5Var;
        this.b = i;
        this.a = file;
        this.c = ss5Var;
    }

    public final void a() {
        this.d.s.b(new ti5(this, gf4.s(null, this.c.a), (byte) 13));
    }

    @Override // java.lang.Runnable
    public final void run() {
        int min;
        Bitmap createScaledBitmap;
        File file = this.a;
        ss5 ss5Var = this.c;
        try {
            String str = "q_" + ss5Var.a.dc_id + "_" + ss5Var.a.id;
            File file2 = new File(gf4.A(4), str.concat(".jpg"));
            try {
                if (file2.exists() || !file.exists()) {
                    a();
                    return;
                }
                if (ss5Var.e) {
                    Point point = am.q;
                    min = Math.max(point.x, point.y);
                } else {
                    Point point2 = am.q;
                    min = Math.min(ru7.J2, Math.min(point2.x, point2.y) / 4);
                }
                byte b = this.b;
                Bitmap bitmap = null;
                if (b == 0) {
                    float f = min;
                    bitmap = us5.H(file.toString(), null, f, f, false);
                } else {
                    if (b == 2) {
                        bitmap = ifa.q(ss5Var.e ? 2 : 1, file.toString());
                    } else if (b == 3) {
                        String lowerCase = file.toString().toLowerCase();
                        if (lowerCase.endsWith("mp4")) {
                            bitmap = ifa.q(ss5Var.e ? 2 : 1, file.toString());
                        } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                            float f2 = min;
                            bitmap = us5.H(lowerCase, null, f2, f2, false);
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
                bitmap.compress(Bitmap.CompressFormat.JPEG, ss5Var.e ? 83 : 60, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                am.f3(new v15((Object) this, (Object) str, (Object) new ArrayList(ss5Var.c), (Object) new BitmapDrawable(bitmap), (Object) new ArrayList(ss5Var.d), (byte) 9));
            } catch (Throwable th) {
                th = th;
                lf4.g(th, true);
                a();
            }
        } catch (Throwable th2) {
            th = th2;
            lf4.g(th, true);
            a();
        }
    }
}
