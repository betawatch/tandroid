// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class cr5 implements Runnable {
    public final File a;
    public final byte b;
    public final br5 c;
    public final /* synthetic */ dr5 d;

    /* JADX WARN: Multi-variable type inference failed */
    public cr5(dr5 dr5Var, int i, File file, br5 br5Var) {
        this.d = dr5Var;
        this.b = i;
        this.a = file;
        this.c = br5Var;
    }

    public final void a() {
        this.d.s.b(new pk5(this, qe4.s(null, this.c.a), (byte) 8));
    }

    @Override // java.lang.Runnable
    public final void run() {
        int min;
        Bitmap createScaledBitmap;
        File file = this.a;
        br5 br5Var = this.c;
        try {
            String str = "q_" + br5Var.a.dc_id + "_" + br5Var.a.id;
            File file2 = new File(qe4.A(4), str.concat(".jpg"));
            try {
                if (file2.exists() || !file.exists()) {
                    a();
                    return;
                }
                if (br5Var.e) {
                    Point point = pl.q;
                    min = Math.max(point.x, point.y);
                } else {
                    Point point2 = pl.q;
                    min = Math.min(es7.J2, Math.min(point2.x, point2.y) / 4);
                }
                byte b = this.b;
                Bitmap bitmap = null;
                if (b == 0) {
                    float f = min;
                    bitmap = dr5.H(file.toString(), null, f, f, false);
                } else {
                    if (b == 2) {
                        bitmap = dda.q(br5Var.e ? 2 : 1, file.toString());
                    } else if (b == 3) {
                        String lowerCase = file.toString().toLowerCase();
                        if (lowerCase.endsWith("mp4")) {
                            bitmap = dda.q(br5Var.e ? 2 : 1, file.toString());
                        } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                            float f2 = min;
                            bitmap = dr5.H(lowerCase, null, f2, f2, false);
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
                bitmap.compress(Bitmap.CompressFormat.JPEG, br5Var.e ? 83 : 60, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                pl.e3(new d05((Object) this, (Object) str, (Object) new ArrayList(br5Var.c), (Object) new BitmapDrawable(bitmap), (Object) new ArrayList(br5Var.d), (byte) 9));
            } catch (Throwable th) {
                th = th;
                ve4.g(th, true);
                a();
            }
        } catch (Throwable th2) {
            th = th2;
            ve4.g(th, true);
            a();
        }
    }
}
