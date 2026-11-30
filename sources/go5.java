// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class go5 implements Runnable {
    public final File a;
    public final byte b;
    public final fo5 c;
    public final /* synthetic */ ho5 d;

    /* JADX WARN: Multi-variable type inference failed */
    public go5(ho5 ho5Var, int i, File file, fo5 fo5Var) {
        this.d = ho5Var;
        this.b = i;
        this.a = file;
        this.c = fo5Var;
    }

    public final void a() {
        this.d.s.c(new sh5(this, tc4.s(null, this.c.a), (byte) 8));
    }

    @Override // java.lang.Runnable
    public final void run() {
        int min;
        Bitmap createScaledBitmap;
        File file = this.a;
        fo5 fo5Var = this.c;
        try {
            String str = "q_" + fo5Var.a.dc_id + "_" + fo5Var.a.id;
            File file2 = new File(tc4.A(4), str.concat(".jpg"));
            try {
                if (file2.exists() || !file.exists()) {
                    a();
                    return;
                }
                if (fo5Var.e) {
                    Point point = gl.q;
                    min = Math.max(point.x, point.y);
                } else {
                    Point point2 = gl.q;
                    min = Math.min(ep7.J2, Math.min(point2.x, point2.y) / 4);
                }
                byte b = this.b;
                Bitmap bitmap = null;
                if (b == 0) {
                    float f = min;
                    bitmap = ho5.G(file.toString(), null, f, f, false);
                } else {
                    if (b == 2) {
                        bitmap = eaa.q(fo5Var.e ? 2 : 1, file.toString());
                    } else if (b == 3) {
                        String lowerCase = file.toString().toLowerCase();
                        if (lowerCase.endsWith("mp4")) {
                            bitmap = eaa.q(fo5Var.e ? 2 : 1, file.toString());
                        } else if (lowerCase.endsWith(".jpg") || lowerCase.endsWith(".jpeg") || lowerCase.endsWith(".png") || lowerCase.endsWith(".gif")) {
                            float f2 = min;
                            bitmap = ho5.G(lowerCase, null, f2, f2, false);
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
                bitmap.compress(Bitmap.CompressFormat.JPEG, fo5Var.e ? 83 : 60, fileOutputStream);
                try {
                    fileOutputStream.close();
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                gl.d3(new qx4((Object) this, (Object) str, (Object) new ArrayList(fo5Var.c), (Object) new BitmapDrawable(bitmap), (Object) new ArrayList(fo5Var.d), (byte) 9));
            } catch (Throwable th) {
                th = th;
                yc4.g(th, true);
                a();
            }
        } catch (Throwable th2) {
            th = th2;
            yc4.g(th, true);
            a();
        }
    }
}
