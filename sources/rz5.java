// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rz5 implements Runnable {
    public final File a;
    public final byte b;
    public final qz5 c;
    public final /* synthetic */ sz5 d;

    /* JADX WARN: Multi-variable type inference failed */
    public rz5(sz5 sz5Var, int i, File file, qz5 qz5Var) {
        this.d = sz5Var;
        this.b = i;
        this.a = file;
        this.c = qz5Var;
    }

    public final void a() {
        this.d.s.b(new af5(this, mk4.t(null, this.c.a), (byte) 21));
    }

    @Override // java.lang.Runnable
    public final void run() {
        int min;
        Bitmap createScaledBitmap;
        File file = this.a;
        qz5 qz5Var = this.c;
        try {
            String str = "q_" + qz5Var.a.dc_id + "_" + qz5Var.a.id;
            File file2 = new File(mk4.B(4), str.concat(".jpg"));
            try {
                if (file2.exists() || !file.exists()) {
                    a();
                    return;
                }
                if (qz5Var.e) {
                    Point point = cn.q;
                    min = Math.max(point.x, point.y);
                } else {
                    Point point2 = cn.q;
                    min = Math.min(v28.J2, Math.min(point2.x, point2.y) / 4);
                }
                byte b = this.b;
                Bitmap bitmap = null;
                if (b == 0) {
                    float f = min;
                    bitmap = sz5.H(file.toString(), null, f, f, false);
                } else {
                    if (b == 2) {
                        bitmap = epa.q(qz5Var.e ? 2 : 1, file.toString());
                    } else if (b == 3) {
                        String lowerCase = file.toString().toLowerCase();
                        if (lowerCase.endsWith("mp4")) {
                            bitmap = epa.q(qz5Var.e ? 2 : 1, file.toString());
                        } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                            float f2 = min;
                            bitmap = sz5.H(lowerCase, null, f2, f2, false);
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
                bitmap.compress(Bitmap.CompressFormat.JPEG, qz5Var.e ? 83 : 60, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                cn.g3(new m75((Object) this, (Object) str, (Object) new ArrayList(qz5Var.c), (Object) new BitmapDrawable(bitmap), (Object) new ArrayList(qz5Var.d), (byte) 10));
            } catch (Throwable th) {
                th = th;
                rk4.g(th, true);
                a();
            }
        } catch (Throwable th2) {
            th = th2;
            rk4.g(th, true);
            a();
        }
    }
}
