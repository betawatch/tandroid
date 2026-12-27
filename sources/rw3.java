// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ww3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ rw3(ww3 ww3Var, File file, byte b) {
        this.a = b;
        this.b = ww3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        ww3 ww3Var = this.b;
        switch (b) {
            case 0:
                if (ww3Var.c && ww3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), ww3Var.getContext(), 1, null, null, new sw3(ww3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                ww3Var.r.c(file);
                if (ww3Var.c && ww3Var.r != null) {
                    an.h3(new rw3(ww3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.b0(file.getAbsolutePath(), ww3Var.getContext(), 0, null, null, new sw3(ww3Var, (byte) 2));
                break;
        }
    }
}
