// default package

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class j50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ea7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ q07 d;
    public final /* synthetic */ File e;

    public /* synthetic */ j50(ea7 ea7Var, long j, q07 q07Var, File file, byte b) {
        this.a = b;
        this.b = ea7Var;
        this.c = j;
        this.d = q07Var;
        this.e = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.e;
        q07 q07Var = this.d;
        long j = this.c;
        ea7 ea7Var = this.b;
        switch (b) {
            case 0:
                if (((k50) ea7Var.c).e.remove(Long.valueOf(j))) {
                    Set set = l90.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        l90.a.remove(absolutePath);
                    }
                    MediaController mediaController = q07Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        break;
                    }
                }
                break;
            default:
                k50 k50Var = (k50) ea7Var.c;
                if (!k50Var.i) {
                    k50Var.e.add(Long.valueOf(j));
                    Set set2 = l90.a;
                    String absolutePath2 = file.getAbsolutePath();
                    if (absolutePath2 != null) {
                        l90.a.add(absolutePath2);
                    }
                    q07Var.a.k1 = file;
                    break;
                }
                break;
        }
    }
}
