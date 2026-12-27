// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vw3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ qw3(vw3 vw3Var, File file, byte b) {
        this.a = b;
        this.b = vw3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        vw3 vw3Var = this.b;
        switch (b) {
            case 0:
                if (vw3Var.c && vw3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), vw3Var.getContext(), 1, null, null, new rw3(vw3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                vw3Var.r.c(file);
                if (vw3Var.c && vw3Var.r != null) {
                    an.h3(new qw3(vw3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.b0(file.getAbsolutePath(), vw3Var.getContext(), 0, null, null, new rw3(vw3Var, (byte) 2));
                break;
        }
    }
}
