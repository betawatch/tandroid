// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ds3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ is3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ ds3(is3 is3Var, File file, byte b) {
        this.a = b;
        this.b = is3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        is3 is3Var = this.b;
        switch (b) {
            case 0:
                if (is3Var.c && is3Var.r != null) {
                    MediaController.g0(file.getAbsolutePath(), is3Var.getContext(), 1, null, null, new es3(is3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                is3Var.r.c(file);
                if (is3Var.c && is3Var.r != null) {
                    pl.e3(new ds3(is3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.g0(file.getAbsolutePath(), is3Var.getContext(), 0, null, null, new es3(is3Var, (byte) 2));
                break;
        }
    }
}
