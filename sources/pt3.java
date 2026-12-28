// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ pt3(ut3 ut3Var, File file, byte b) {
        this.a = b;
        this.b = ut3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        ut3 ut3Var = this.b;
        switch (b) {
            case 0:
                if (ut3Var.c && ut3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), ut3Var.getContext(), 1, null, null, new qt3(ut3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                ut3Var.r.c(file);
                if (ut3Var.c && ut3Var.r != null) {
                    nm.h3(new pt3(ut3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.b0(file.getAbsolutePath(), ut3Var.getContext(), 0, null, null, new qt3(ut3Var, (byte) 2));
                break;
        }
    }
}
