// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sq3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ nq3(sq3 sq3Var, File file, byte b) {
        this.a = b;
        this.b = sq3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        sq3 sq3Var = this.b;
        switch (b) {
            case 0:
                if (sq3Var.c && sq3Var.r != null) {
                    MediaController.g0(file.getAbsolutePath(), sq3Var.getContext(), 1, null, null, new oq3(sq3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                sq3Var.r.c(file);
                if (sq3Var.c && sq3Var.r != null) {
                    hl.d3(new nq3(sq3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.g0(file.getAbsolutePath(), sq3Var.getContext(), 0, null, null, new oq3(sq3Var, (byte) 2));
                break;
        }
    }
}
