// default package

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class q30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj2 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ rr6 d;
    public final /* synthetic */ File e;

    public /* synthetic */ q30(aj2 aj2Var, long j, rr6 rr6Var, File file, byte b) {
        this.a = b;
        this.b = aj2Var;
        this.c = j;
        this.d = rr6Var;
        this.e = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.e;
        rr6 rr6Var = this.d;
        long j = this.c;
        aj2 aj2Var = this.b;
        switch (b) {
            case 0:
                if (((r30) aj2Var.c).e.remove(Long.valueOf(j))) {
                    q70.b(file);
                    MediaController mediaController = rr6Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        break;
                    }
                }
                break;
            default:
                r30 r30Var = (r30) aj2Var.c;
                if (!r30Var.h) {
                    r30Var.e.add(Long.valueOf(j));
                    Set set = q70.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        q70.a.add(absolutePath);
                    }
                    rr6Var.a.k1 = file;
                    break;
                }
                break;
        }
    }
}
