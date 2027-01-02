// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class qq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vq3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ qq3(vq3 vq3Var, File file, byte b) {
        this.a = b;
        this.b = vq3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        vq3 vq3Var = this.b;
        switch (b) {
            case 0:
                if (vq3Var.c && vq3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), vq3Var.getContext(), 1, null, null, new rq3(vq3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                vq3Var.r.c(file);
                if (vq3Var.c && vq3Var.r != null) {
                    pm.h3(new qq3(vq3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.b0(file.getAbsolutePath(), vq3Var.getContext(), 0, null, null, new rq3(vq3Var, (byte) 2));
                break;
        }
    }
}
