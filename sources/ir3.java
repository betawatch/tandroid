// default package

import java.io.File;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ir3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr3 b;
    public final /* synthetic */ File c;

    public /* synthetic */ ir3(nr3 nr3Var, File file, byte b) {
        this.a = b;
        this.b = nr3Var;
        this.c = file;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        File file = this.c;
        nr3 nr3Var = this.b;
        switch (b) {
            case 0:
                if (nr3Var.c && nr3Var.r != null) {
                    MediaController.g0(file.getAbsolutePath(), nr3Var.getContext(), 1, null, null, new jr3(nr3Var, (byte) 1));
                    break;
                }
                break;
            case 1:
                nr3Var.r.c(file);
                if (nr3Var.c && nr3Var.r != null) {
                    gl.d3(new ir3(nr3Var, file, b2));
                    break;
                }
                break;
            default:
                MediaController.g0(file.getAbsolutePath(), nr3Var.getContext(), 0, null, null, new jr3(nr3Var, (byte) 2));
                break;
        }
    }
}
