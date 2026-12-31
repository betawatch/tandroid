// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rq5 implements Runnable {
    public final File a;
    public final byte b;
    public final qq5 c;
    public final /* synthetic */ sq5 d;

    /* JADX WARN: Multi-variable type inference failed */
    public rq5(sq5 sq5Var, int i, File file, qq5 qq5Var) {
        this.d = sq5Var;
        this.b = i;
        this.a = file;
        this.c = qq5Var;
    }

    public final void a() {
        this.d.s.b(new b85(this, le4.t(null, this.c.a), (byte) 21));
    }

    @Override // java.lang.Runnable
    public final void run() {
        int min;
        Bitmap createScaledBitmap;
        File file = this.a;
        qq5 qq5Var = this.c;
        try {
            String str = "q_" + qq5Var.a.dc_id + "_" + qq5Var.a.id;
            File file2 = new File(le4.B(4), str.concat(".jpg"));
            try {
                if (file2.exists() || !file.exists()) {
                    a();
                    return;
                }
                if (qq5Var.e) {
                    Point point = pm.q;
                    min = Math.max(point.x, point.y);
                } else {
                    Point point2 = pm.q;
                    min = Math.min(ws7.J2, Math.min(point2.x, point2.y) / 4);
                }
                byte b = this.b;
                Bitmap bitmap = null;
                if (b == 0) {
                    float f = min;
                    bitmap = sq5.H(file.toString(), null, f, f, false);
                } else {
                    if (b == 2) {
                        bitmap = hba.q(qq5Var.e ? 2 : 1, file.toString());
                    } else if (b == 3) {
                        String lowerCase = file.toString().toLowerCase();
                        if (lowerCase.endsWith("mp4")) {
                            bitmap = hba.q(qq5Var.e ? 2 : 1, file.toString());
                        } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                            float f2 = min;
                            bitmap = sq5.H(lowerCase, null, f2, f2, false);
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
                bitmap.compress(Bitmap.CompressFormat.JPEG, qq5Var.e ? 83 : 60, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                pm.h3(new t05((Object) this, (Object) str, (Object) new ArrayList(qq5Var.c), (Object) new BitmapDrawable(bitmap), (Object) new ArrayList(qq5Var.d), (byte) 10));
            } catch (Throwable th) {
                th = th;
                qe4.g(th, true);
                a();
            }
        } catch (Throwable th2) {
            th = th2;
            qe4.g(th, true);
            a();
        }
    }
}
