// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class gq5 implements Runnable {
    public final File a;
    public final byte b;
    public final fq5 c;
    public final /* synthetic */ hq5 d;

    /* JADX WARN: Multi-variable type inference failed */
    public gq5(hq5 hq5Var, int i, File file, fq5 fq5Var) {
        this.d = hq5Var;
        this.b = i;
        this.a = file;
        this.c = fq5Var;
    }

    public final void a() {
        this.d.s.c(new tj5(this, ud4.s(null, this.c.a), (byte) 8));
    }

    @Override // java.lang.Runnable
    public final void run() {
        int min;
        Bitmap createScaledBitmap;
        File file = this.a;
        fq5 fq5Var = this.c;
        try {
            String str = "q_" + fq5Var.a.dc_id + "_" + fq5Var.a.id;
            File file2 = new File(ud4.A(4), str.concat(".jpg"));
            try {
                if (file2.exists() || !file.exists()) {
                    a();
                    return;
                }
                if (fq5Var.e) {
                    Point point = gl.q;
                    min = Math.max(point.x, point.y);
                } else {
                    Point point2 = gl.q;
                    min = Math.min(or7.J2, Math.min(point2.x, point2.y) / 4);
                }
                byte b = this.b;
                Bitmap bitmap = null;
                if (b == 0) {
                    float f = min;
                    bitmap = hq5.G(file.toString(), null, f, f, false);
                } else {
                    if (b == 2) {
                        bitmap = oca.q(fq5Var.e ? 2 : 1, file.toString());
                    } else if (b == 3) {
                        String lowerCase = file.toString().toLowerCase();
                        if (lowerCase.endsWith("mp4")) {
                            bitmap = oca.q(fq5Var.e ? 2 : 1, file.toString());
                        } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                            float f2 = min;
                            bitmap = hq5.G(lowerCase, null, f2, f2, false);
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
                bitmap.compress(Bitmap.CompressFormat.JPEG, fq5Var.e ? 83 : 60, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                gl.d3(new hz4((Object) this, (Object) str, (Object) new ArrayList(fq5Var.c), (Object) new BitmapDrawable(bitmap), (Object) new ArrayList(fq5Var.d), (byte) 9));
            } catch (Throwable th) {
                th = th;
                zd4.g(th, true);
                a();
            }
        } catch (Throwable th2) {
            th = th2;
            zd4.g(th, true);
            a();
        }
    }
}
