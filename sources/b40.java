// default package

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class b40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj2 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ nt6 d;
    public final /* synthetic */ File e;

    public /* synthetic */ b40(jj2 jj2Var, long j, nt6 nt6Var, File file, byte b) {
        this.a = b;
        this.b = jj2Var;
        this.c = j;
        this.d = nt6Var;
        this.e = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.e;
        nt6 nt6Var = this.d;
        long j = this.c;
        jj2 jj2Var = this.b;
        switch (b) {
            case 0:
                if (((c40) jj2Var.c).e.remove(Long.valueOf(j))) {
                    b80.b(file);
                    MediaController mediaController = nt6Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        break;
                    }
                }
                break;
            default:
                c40 c40Var = (c40) jj2Var.c;
                if (!c40Var.h) {
                    c40Var.e.add(Long.valueOf(j));
                    Set set = b80.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        b80.a.add(absolutePath);
                    }
                    nt6Var.a.k1 = file;
                    break;
                }
                break;
        }
    }
}
