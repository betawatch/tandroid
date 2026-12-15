// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tt5 implements Runnable {
    public final File a;
    public final byte b;
    public final st5 c;
    public final /* synthetic */ ut5 d;

    /* JADX WARN: Multi-variable type inference failed */
    public tt5(ut5 ut5Var, int i, File file, st5 st5Var) {
        this.d = ut5Var;
        this.b = i;
        this.a = file;
        this.c = st5Var;
    }

    public final void a() {
        this.d.s.b(new uj5(this, xf4.s(null, this.c.a), (byte) 12));
    }

    @Override // java.lang.Runnable
    public final void run() {
        int min;
        Bitmap createScaledBitmap;
        File file = this.a;
        st5 st5Var = this.c;
        try {
            String str = "q_" + st5Var.a.dc_id + "_" + st5Var.a.id;
            File file2 = new File(xf4.A(4), str.concat(".jpg"));
            try {
                if (file2.exists() || !file.exists()) {
                    a();
                    return;
                }
                if (st5Var.e) {
                    Point point = bm.q;
                    min = Math.max(point.x, point.y);
                } else {
                    Point point2 = bm.q;
                    min = Math.min(uv7.J2, Math.min(point2.x, point2.y) / 4);
                }
                byte b = this.b;
                Bitmap bitmap = null;
                if (b == 0) {
                    float f = min;
                    bitmap = ut5.H(file.toString(), null, f, f, false);
                } else {
                    if (b == 2) {
                        bitmap = tga.q(st5Var.e ? 2 : 1, file.toString());
                    } else if (b == 3) {
                        String lowerCase = file.toString().toLowerCase();
                        if (lowerCase.endsWith("mp4")) {
                            bitmap = tga.q(st5Var.e ? 2 : 1, file.toString());
                        } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                            float f2 = min;
                            bitmap = ut5.H(lowerCase, null, f2, f2, false);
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
                bitmap.compress(Bitmap.CompressFormat.JPEG, st5Var.e ? 83 : 60, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                bm.f3(new o25((Object) this, (Object) str, (Object) new ArrayList(st5Var.c), (Object) new BitmapDrawable(bitmap), (Object) new ArrayList(st5Var.d), (byte) 9));
            } catch (Throwable th) {
                th = th;
                cg4.g(th, true);
                a();
            }
        } catch (Throwable th2) {
            th = th2;
            cg4.g(th, true);
            a();
        }
    }
}
