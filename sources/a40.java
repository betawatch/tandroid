// default package

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj2 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ du6 d;
    public final /* synthetic */ File e;

    public /* synthetic */ a40(vj2 vj2Var, long j, du6 du6Var, File file, byte b) {
        this.a = b;
        this.b = vj2Var;
        this.c = j;
        this.d = du6Var;
        this.e = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.e;
        du6 du6Var = this.d;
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
                    MediaController mediaController = du6Var.a;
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
                    du6Var.a.h1 = file;
                    break;
                }
                break;
        }
    }
}
