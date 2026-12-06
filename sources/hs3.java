// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class hs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ hs3(ms3 ms3Var, File file, byte b) {
        this.a = b;
        this.b = ms3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        ms3 ms3Var = this.b;
        switch (b) {
            case 0:
                if (ms3Var.c && ms3Var.r != null) {
                    MediaController.g0(file.getAbsolutePath(), ms3Var.getContext(), 1, null, null, new is3(ms3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                ms3Var.r.c(file);
                if (ms3Var.c && ms3Var.r != null) {
                    ul.e3(new hs3(ms3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.g0(file.getAbsolutePath(), ms3Var.getContext(), 0, null, null, new is3(ms3Var, (byte) 2));
                break;
        }
    }
}
