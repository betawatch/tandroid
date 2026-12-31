// default package

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class p40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e17 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ pr6 d;
    public final /* synthetic */ File e;

    public /* synthetic */ p40(e17 e17Var, long j, pr6 pr6Var, File file, byte b) {
        this.a = b;
        this.b = e17Var;
        this.c = j;
        this.d = pr6Var;
        this.e = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.e;
        pr6 pr6Var = this.d;
        long j = this.c;
        e17 e17Var = this.b;
        switch (b) {
            case 0:
                if (((q40) e17Var.c).e.remove(Long.valueOf(j))) {
                    Set set = q80.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        q80.a.remove(absolutePath);
                    }
                    MediaController mediaController = pr6Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        break;
                    }
                }
                break;
            default:
                q40 q40Var = (q40) e17Var.c;
                if (!q40Var.i) {
                    q40Var.e.add(Long.valueOf(j));
                    Set set2 = q80.a;
                    String absolutePath2 = file.getAbsolutePath();
                    if (absolutePath2 != null) {
                        q80.a.add(absolutePath2);
                    }
                    pr6Var.a.k1 = file;
                    break;
                }
                break;
        }
    }
}
