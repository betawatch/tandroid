// default package

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class r30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj2 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ cs6 d;
    public final /* synthetic */ File e;

    public /* synthetic */ r30(aj2 aj2Var, long j, cs6 cs6Var, File file, byte b) {
        this.a = b;
        this.b = aj2Var;
        this.c = j;
        this.d = cs6Var;
        this.e = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.e;
        cs6 cs6Var = this.d;
        long j = this.c;
        aj2 aj2Var = this.b;
        switch (b) {
            case 0:
                if (((s30) aj2Var.c).e.remove(Long.valueOf(j))) {
                    r70.b(file);
                    MediaController mediaController = cs6Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        break;
                    }
                }
                break;
            default:
                s30 s30Var = (s30) aj2Var.c;
                if (!s30Var.h) {
                    s30Var.e.add(Long.valueOf(j));
                    Set set = r70.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        r70.a.add(absolutePath);
                    }
                    cs6Var.a.k1 = file;
                    break;
                }
                break;
        }
    }
}
