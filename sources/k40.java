// default package

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class k40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk2 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ a07 d;
    public final /* synthetic */ File e;

    public /* synthetic */ k40(yk2 yk2Var, long j, a07 a07Var, File file, byte b) {
        this.a = b;
        this.b = yk2Var;
        this.c = j;
        this.d = a07Var;
        this.e = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.e;
        a07 a07Var = this.d;
        long j = this.c;
        yk2 yk2Var = this.b;
        switch (b) {
            case 0:
                if (((l40) yk2Var.c).e.remove(Long.valueOf(j))) {
                    Set set = n80.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        n80.a.remove(absolutePath);
                    }
                    MediaController mediaController = a07Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        break;
                    }
                }
                break;
            default:
                l40 l40Var = (l40) yk2Var.c;
                if (!l40Var.i) {
                    l40Var.e.add(Long.valueOf(j));
                    Set set2 = n80.a;
                    String absolutePath2 = file.getAbsolutePath();
                    if (absolutePath2 != null) {
                        n80.a.add(absolutePath2);
                    }
                    a07Var.a.k1 = file;
                    break;
                }
                break;
        }
    }
}
