// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class qt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ qt3(vt3 vt3Var, File file, byte b) {
        this.a = b;
        this.b = vt3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        vt3 vt3Var = this.b;
        switch (b) {
            case 0:
                if (vt3Var.c && vt3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), vt3Var.getContext(), 1, null, null, new rt3(vt3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                vt3Var.r.c(file);
                if (vt3Var.c && vt3Var.r != null) {
                    nm.h3(new qt3(vt3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.b0(file.getAbsolutePath(), vt3Var.getContext(), 0, null, null, new rt3(vt3Var, (byte) 2));
                break;
        }
    }
}
