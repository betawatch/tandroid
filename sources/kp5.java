// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kp5 implements Runnable {
    public final File a;
    public final byte b;
    public final jp5 c;
    public final /* synthetic */ lp5 d;

    /* JADX WARN: Multi-variable type inference failed */
    public kp5(lp5 lp5Var, int i, File file, jp5 jp5Var) {
        this.d = lp5Var;
        this.b = i;
        this.a = file;
        this.c = jp5Var;
    }

    public final void a() {
        this.d.s.c(new qi5(this, zc4.s(null, this.c.a), (byte) 9));
    }

    @Override // java.lang.Runnable
    public final void run() {
        int min;
        Bitmap createScaledBitmap;
        File file = this.a;
        jp5 jp5Var = this.c;
        try {
            String str = "q_" + jp5Var.a.dc_id + "_" + jp5Var.a.id;
            File file2 = new File(zc4.A(4), str.concat(".jpg"));
            try {
                if (file2.exists() || !file.exists()) {
                    a();
                    return;
                }
                if (jp5Var.e) {
                    Point point = hl.q;
                    min = Math.max(point.x, point.y);
                } else {
                    Point point2 = hl.q;
                    min = Math.min(lq7.J2, Math.min(point2.x, point2.y) / 4);
                }
                byte b = this.b;
                Bitmap bitmap = null;
                if (b == 0) {
                    float f = min;
                    bitmap = lp5.G(file.toString(), null, f, f, false);
                } else {
                    if (b == 2) {
                        bitmap = kba.q(jp5Var.e ? 2 : 1, file.toString());
                    } else if (b == 3) {
                        String lowerCase = file.toString().toLowerCase();
                        if (lowerCase.endsWith("mp4")) {
                            bitmap = kba.q(jp5Var.e ? 2 : 1, file.toString());
                        } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                            float f2 = min;
                            bitmap = lp5.G(lowerCase, null, f2, f2, false);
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
                bitmap.compress(Bitmap.CompressFormat.JPEG, jp5Var.e ? 83 : 60, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                hl.d3(new ly4((Object) this, (Object) str, (Object) new ArrayList(jp5Var.c), (Object) new BitmapDrawable(bitmap), (Object) new ArrayList(jp5Var.d), (byte) 9));
            } catch (Throwable th) {
                th = th;
                ed4.g(th, true);
                a();
            }
        } catch (Throwable th2) {
            th = th2;
            ed4.g(th, true);
            a();
        }
    }
}
