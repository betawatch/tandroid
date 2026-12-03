// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ cs3(hs3 hs3Var, File file, byte b) {
        this.a = b;
        this.b = hs3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        hs3 hs3Var = this.b;
        switch (b) {
            case 0:
                if (hs3Var.c && hs3Var.r != null) {
                    MediaController.g0(file.getAbsolutePath(), hs3Var.getContext(), 1, null, null, new ds3(hs3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                hs3Var.r.c(file);
                if (hs3Var.c && hs3Var.r != null) {
                    pl.e3(new cs3(hs3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.g0(file.getAbsolutePath(), hs3Var.getContext(), 0, null, null, new ds3(hs3Var, (byte) 2));
                break;
        }
    }
}
