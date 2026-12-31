// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class as3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ as3(fs3 fs3Var, File file, byte b) {
        this.a = b;
        this.b = fs3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        fs3 fs3Var = this.b;
        switch (b) {
            case 0:
                if (fs3Var.c && fs3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), fs3Var.getContext(), 1, null, null, new bs3(fs3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                fs3Var.r.c(file);
                if (fs3Var.c && fs3Var.r != null) {
                    pm.h3(new as3(fs3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.b0(file.getAbsolutePath(), fs3Var.getContext(), 0, null, null, new bs3(fs3Var, (byte) 2));
                break;
        }
    }
}
