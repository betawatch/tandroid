// default package

import java.io.File;
import java.util.Set;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class o40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xy6 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ya3 d;
    public final /* synthetic */ File e;

    public /* synthetic */ o40(xy6 xy6Var, long j, ya3 ya3Var, File file, byte b) {
        this.a = b;
        this.b = xy6Var;
        this.c = j;
        this.d = ya3Var;
        this.e = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        File file = this.e;
        ya3 ya3Var = this.d;
        long j = this.c;
        xy6 xy6Var = this.b;
        switch (b) {
            case 0:
                if (((p40) xy6Var.c).e.remove(Long.valueOf(j))) {
                    Set set = p80.a;
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath != null) {
                        p80.a.remove(absolutePath);
                    }
                    MediaController mediaController = (MediaController) ya3Var.b;
                    if (file.equals(mediaController.k1)) {
                        mediaController.k1 = null;
                        break;
                    }
                }
                break;
            default:
                p40 p40Var = (p40) xy6Var.c;
                if (!p40Var.i) {
                    p40Var.e.add(Long.valueOf(j));
                    Set set2 = p80.a;
                    String absolutePath2 = file.getAbsolutePath();
                    if (absolutePath2 != null) {
                        p80.a.add(absolutePath2);
                    }
                    ((MediaController) ya3Var.b).k1 = file;
                    break;
                }
                break;
        }
    }
}
