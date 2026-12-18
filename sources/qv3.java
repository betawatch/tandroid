// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qv3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vv3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ qv3(vv3 vv3Var, File file, byte b) {
        this.a = b;
        this.b = vv3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        vv3 vv3Var = this.b;
        switch (b) {
            case 0:
                if (vv3Var.c && vv3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), vv3Var.getContext(), 1, null, null, new rv3(vv3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                vv3Var.r.c(file);
                if (vv3Var.c && vv3Var.r != null) {
                    cm.f3(new qv3(vv3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.b0(file.getAbsolutePath(), vv3Var.getContext(), 0, null, null, new rv3(vv3Var, (byte) 2));
                break;
        }
    }
}
