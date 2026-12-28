// default package

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class u40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v37 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ gu6 d;
    public final /* synthetic */ File e;

    public /* synthetic */ u40(v37 v37Var, long j, gu6 gu6Var, File file, byte b) {
        this.a = b;
        this.b = v37Var;
        this.c = j;
        this.d = gu6Var;
        this.e = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.e;
        gu6 gu6Var = this.d;
        long j = this.c;
        v37 v37Var = this.b;
        switch (b) {
            case 0:
                if (((v40) v37Var.c).e.remove(Long.valueOf(j))) {
                    Set set = v80.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        v80.a.remove(absolutePath);
                    }
                    MediaController mediaController = gu6Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        break;
                    }
                }
                break;
            default:
                v40 v40Var = (v40) v37Var.c;
                if (!v40Var.i) {
                    v40Var.e.add(Long.valueOf(j));
                    Set set2 = v80.a;
                    String absolutePath2 = file.getAbsolutePath();
                    if (absolutePath2 != null) {
                        v80.a.add(absolutePath2);
                    }
                    gu6Var.a.k1 = file;
                    break;
                }
                break;
        }
    }
}
