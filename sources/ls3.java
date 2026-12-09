// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ls3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qs3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ ls3(qs3 qs3Var, File file, byte b) {
        this.a = b;
        this.b = qs3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        qs3 qs3Var = this.b;
        switch (b) {
            case 0:
                if (qs3Var.c && qs3Var.r != null) {
                    MediaController.g0(file.getAbsolutePath(), qs3Var.getContext(), 1, null, null, new ms3(qs3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                qs3Var.r.c(file);
                if (qs3Var.c && qs3Var.r != null) {
                    bm.f3(new ls3(qs3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.g0(file.getAbsolutePath(), qs3Var.getContext(), 0, null, null, new ms3(qs3Var, (byte) 2));
                break;
        }
    }
}
