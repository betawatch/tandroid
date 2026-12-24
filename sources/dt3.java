// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ it3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ dt3(it3 it3Var, File file, byte b) {
        this.a = b;
        this.b = it3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        it3 it3Var = this.b;
        switch (b) {
            case 0:
                if (it3Var.c && it3Var.r != null) {
                    MediaController.b0(file.getAbsolutePath(), it3Var.getContext(), 1, null, null, new et3(it3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                it3Var.r.c(file);
                if (it3Var.c && it3Var.r != null) {
                    bm.g3(new dt3(it3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.b0(file.getAbsolutePath(), it3Var.getContext(), 0, null, null, new et3(it3Var, (byte) 2));
                break;
        }
    }
}
