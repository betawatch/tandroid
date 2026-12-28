// default package

import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bm0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Bitmap b;

    public /* synthetic */ bm0(Bitmap bitmap, byte b) {
        this.a = b;
        this.b = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Bitmap bitmap = this.b;
        switch (b) {
            case 0:
                try {
                    bitmap.recycle();
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(a.h(), "icthumb.jpg"));
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (Throwable unused2) {
                }
                bitmap.recycle();
                return;
        }
    }
}
