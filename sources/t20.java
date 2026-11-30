// default package

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class t20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th2 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ xo6 d;
    public final /* synthetic */ File e;

    public /* synthetic */ t20(th2 th2Var, long j, xo6 xo6Var, File file, byte b) {
        this.a = b;
        this.b = th2Var;
        this.c = j;
        this.d = xo6Var;
        this.e = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.e;
        xo6 xo6Var = this.d;
        long j = this.c;
        th2 th2Var = this.b;
        switch (b) {
            case 0:
                if (((u20) th2Var.c).e.remove(Long.valueOf(j))) {
                    t60.b(file);
                    MediaController mediaController = xo6Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        break;
                    }
                }
                break;
            default:
                u20 u20Var = (u20) th2Var.c;
                if (!u20Var.h) {
                    u20Var.e.add(Long.valueOf(j));
                    Set set = t60.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        t60.a.add(absolutePath);
                    }
                    xo6Var.a.k1 = file;
                    break;
                }
                break;
        }
    }
}
