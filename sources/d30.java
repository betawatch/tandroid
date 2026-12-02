// default package

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class d30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni2 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ xq6 d;
    public final /* synthetic */ File e;

    public /* synthetic */ d30(ni2 ni2Var, long j, xq6 xq6Var, File file, byte b) {
        this.a = b;
        this.b = ni2Var;
        this.c = j;
        this.d = xq6Var;
        this.e = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.e;
        xq6 xq6Var = this.d;
        long j = this.c;
        ni2 ni2Var = this.b;
        switch (b) {
            case 0:
                if (((e30) ni2Var.c).e.remove(Long.valueOf(j))) {
                    d70.b(file);
                    MediaController mediaController = xq6Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        break;
                    }
                }
                break;
            default:
                e30 e30Var = (e30) ni2Var.c;
                if (!e30Var.h) {
                    e30Var.e.add(Long.valueOf(j));
                    Set set = d70.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        d70.a.add(absolutePath);
                    }
                    xq6Var.a.k1 = file;
                    break;
                }
                break;
        }
    }
}
