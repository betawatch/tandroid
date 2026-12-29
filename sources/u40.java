// default package

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class u40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c57 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ mv6 d;
    public final /* synthetic */ File e;

    public /* synthetic */ u40(c57 c57Var, long j, mv6 mv6Var, File file, byte b) {
        this.a = b;
        this.b = c57Var;
        this.c = j;
        this.d = mv6Var;
        this.e = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.e;
        mv6 mv6Var = this.d;
        long j = this.c;
        c57 c57Var = this.b;
        switch (b) {
            case 0:
                if (((v40) c57Var.c).e.remove(Long.valueOf(j))) {
                    Set set = v80.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        v80.a.remove(absolutePath);
                    }
                    MediaController mediaController = mv6Var.a;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        break;
                    }
                }
                break;
            default:
                v40 v40Var = (v40) c57Var.c;
                if (!v40Var.i) {
                    v40Var.e.add(Long.valueOf(j));
                    Set set2 = v80.a;
                    String absolutePath2 = file.getAbsolutePath();
                    if (absolutePath2 != null) {
                        v80.a.add(absolutePath2);
                    }
                    mv6Var.a.k1 = file;
                    break;
                }
                break;
        }
    }
}
