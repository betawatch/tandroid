// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class at3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ft3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ at3(ft3 ft3Var, File file, byte b) {
        this.a = b;
        this.b = ft3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        ft3 ft3Var = this.b;
        switch (b) {
            case 0:
                if (ft3Var.c && ft3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), ft3Var.getContext(), 1, null, null, new bt3(ft3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                ft3Var.r.c(file);
                if (ft3Var.c && ft3Var.r != null) {
                    bm.f3(new at3(ft3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.b0(file.getAbsolutePath(), ft3Var.getContext(), 0, null, null, new bt3(ft3Var, (byte) 2));
                break;
        }
    }
}
