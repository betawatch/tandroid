// default package

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class a40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj2 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ cu6 d;
    public final /* synthetic */ File e;

    public /* synthetic */ a40(vj2 vj2Var, long j, cu6 cu6Var, File file, byte b) {
        this.a = b;
        this.b = vj2Var;
        this.c = j;
        this.d = cu6Var;
        this.e = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.e;
        cu6 cu6Var = this.d;
        long j = this.c;
        vj2 vj2Var = this.b;
        switch (b) {
            case 0:
                if (((b40) vj2Var.c).e.remove(Long.valueOf(j))) {
                    Set set = c80.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        c80.a.remove(absolutePath);
                    }
                    MediaController mediaController = cu6Var.a;
                    if (file.equals(mediaController.h1)) {
                        mediaController.h1 = null;
                        break;
                    }
                }
                break;
            default:
                b40 b40Var = (b40) vj2Var.c;
                if (!b40Var.i) {
                    b40Var.e.add(Long.valueOf(j));
                    Set set2 = c80.a;
                    String absolutePath2 = file.getAbsolutePath();
                    if (absolutePath2 != null) {
                        c80.a.add(absolutePath2);
                    }
                    cu6Var.a.h1 = file;
                    break;
                }
                break;
        }
    }
}
