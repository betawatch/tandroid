// default package

import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class an0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Bitmap b;

    public /* synthetic */ an0(Bitmap bitmap, byte b) {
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
