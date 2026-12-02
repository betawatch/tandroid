// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gs3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ bs3(gs3 gs3Var, File file, byte b) {
        this.a = b;
        this.b = gs3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        gs3 gs3Var = this.b;
        switch (b) {
            case 0:
                if (gs3Var.c && gs3Var.r != null) {
                    MediaController.f0(file.getAbsolutePath(), gs3Var.getContext(), 1, null, null, new cs3(gs3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                gs3Var.r.c(file);
                if (gs3Var.c && gs3Var.r != null) {
                    ol.d3(new bs3(gs3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.f0(file.getAbsolutePath(), gs3Var.getContext(), 0, null, null, new cs3(gs3Var, (byte) 2));
                break;
        }
    }
}
