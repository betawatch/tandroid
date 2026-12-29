// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class f6i {
    public static volatile File a;

    public static File a(String str) {
        File file = a;
        if (file == null) {
            file = new File(a.b.getCacheDir(), "wallpaper/image");
            a = file;
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str);
    }

    public static Bitmap b(String str) {
        File a2 = a(str);
        Bitmap bitmap = null;
        if (!a2.exists()) {
            return null;
        }
        try {
            bitmap = BitmapFactory.decodeFile(a2.getAbsolutePath());
        } catch (Throwable th) {
            ug4.g(th, true);
        }
        if (bitmap == null) {
            a2.delete();
        }
        return bitmap;
    }

    public static String c(long j) {
        StringBuilder o = nu8.o(j, "photo_", "_w");
        ConcurrentHashMap concurrentHashMap = zwf.a;
        Point point = nm.q;
        o.append(Math.min(1440, Math.min(point.x, point.y)));
        return o.toString();
    }

    public static void d(String str, Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        File a2 = a(str);
        File parentFile = a2.getParentFile();
        StringBuilder l = h50.l(str, ".");
        l.append(Thread.currentThread().getId());
        l.append(".tmp");
        File file = new File(parentFile, l.toString());
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                if (bitmap.hasAlpha() ? bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream) : bitmap.compress(Bitmap.CompressFormat.JPEG, 92, fileOutputStream)) {
                    fileOutputStream.flush();
                    fileOutputStream.getFD().sync();
                    fileOutputStream.close();
                    if (file.renameTo(a2)) {
                    }
                } else {
                    fileOutputStream.close();
                }
            } finally {
            }
        } finally {
            try {
            } finally {
            }
        }
    }
}
