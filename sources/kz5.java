// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kz5 implements Runnable {
    public final File a;
    public final byte b;
    public final jz5 c;
    public final /* synthetic */ lz5 d;

    /* JADX WARN: Multi-variable type inference failed */
    public kz5(lz5 lz5Var, int i, File file, jz5 jz5Var) {
        this.d = lz5Var;
        this.b = i;
        this.a = file;
        this.c = jz5Var;
    }

    public final void a() {
        this.d.s.b(new xe5(this, gk4.t(null, this.c.a), (byte) 21));
    }

    @Override // java.lang.Runnable
    public final void run() {
        int min;
        Bitmap createScaledBitmap;
        File file = this.a;
        jz5 jz5Var = this.c;
        try {
            String str = "q_" + jz5Var.a.dc_id + "_" + jz5Var.a.id;
            File file2 = new File(gk4.B(4), str.concat(".jpg"));
            try {
                if (file2.exists() || !file.exists()) {
                    a();
                    return;
                }
                if (jz5Var.e) {
                    Point point = an.q;
                    min = Math.max(point.x, point.y);
                } else {
                    Point point2 = an.q;
                    min = Math.min(q28.J2, Math.min(point2.x, point2.y) / 4);
                }
                byte b = this.b;
                Bitmap bitmap = null;
                if (b == 0) {
                    float f = min;
                    bitmap = lz5.H(file.toString(), null, f, f, false);
                } else {
                    if (b == 2) {
                        bitmap = xoa.q(jz5Var.e ? 2 : 1, file.toString());
                    } else if (b == 3) {
                        String lowerCase = file.toString().toLowerCase();
                        if (lowerCase.endsWith("mp4")) {
                            bitmap = xoa.q(jz5Var.e ? 2 : 1, file.toString());
                        } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                            float f2 = min;
                            bitmap = lz5.H(lowerCase, null, f2, f2, false);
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
                bitmap.compress(Bitmap.CompressFormat.JPEG, jz5Var.e ? 83 : 60, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                an.h3(new i75((Object) this, (Object) str, (Object) new ArrayList(jz5Var.c), (Object) new BitmapDrawable(bitmap), (Object) new ArrayList(jz5Var.d), (byte) 10));
            } catch (Throwable th) {
                th = th;
                lk4.g(th, true);
                a();
            }
        } catch (Throwable th2) {
            th = th2;
            lk4.g(th, true);
            a();
        }
    }
}
