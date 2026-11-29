// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mr3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ hr3(mr3 mr3Var, File file, byte b) {
        this.a = b;
        this.b = mr3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        mr3 mr3Var = this.b;
        switch (b) {
            case 0:
                if (mr3Var.c && mr3Var.r != null) {
                    MediaController.g0(file.getAbsolutePath(), mr3Var.getContext(), 1, null, null, new ir3(mr3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                mr3Var.r.c(file);
                if (mr3Var.c && mr3Var.r != null) {
                    hm.c3(new hr3(mr3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.g0(file.getAbsolutePath(), mr3Var.getContext(), 0, null, null, new ir3(mr3Var, (byte) 2));
                break;
        }
    }
}
