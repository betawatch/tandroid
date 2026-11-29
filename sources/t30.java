// default package

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class t30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz6 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ rp6 d;
    public final /* synthetic */ File e;

    public /* synthetic */ t30(nz6 nz6Var, long j, rp6 rp6Var, File file, byte b) {
        this.a = b;
        this.b = nz6Var;
        this.c = j;
        this.d = rp6Var;
        this.e = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.e;
        rp6 rp6Var = this.d;
        long j = this.c;
        nz6 nz6Var = this.b;
        switch (b) {
            case 0:
                if (((u30) nz6Var.c).e.remove(Long.valueOf(j))) {
                    t70.b(file);
                    MediaController mediaController = rp6Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        break;
                    }
                }
                break;
            default:
                u30 u30Var = (u30) nz6Var.c;
                if (!u30Var.h) {
                    u30Var.e.add(Long.valueOf(j));
                    Set set = t70.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        t70.a.add(absolutePath);
                    }
                    rp6Var.a.k1 = file;
                    break;
                }
                break;
        }
    }
}
