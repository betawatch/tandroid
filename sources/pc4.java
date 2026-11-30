// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class pc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zc4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ pc4(zc4 zc4Var, String str, byte b) {
        this.a = b;
        this.b = zc4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                zc4 zc4Var = this.b;
                jc4 jc4Var = (jc4) zc4Var.w.remove(this.c);
                if (jc4Var != null && ((ArrayList) jc4Var.e1.d).remove(jc4Var)) {
                    Utilities.d.c(new zb4(jc4Var, b));
                    break;
                }
                break;
            default:
                zc4 zc4Var2 = this.b;
                jc4 jc4Var2 = (jc4) zc4Var2.w.remove(this.c);
                if (jc4Var2 != null && ((ArrayList) jc4Var2.e1.d).remove(jc4Var2)) {
                    Utilities.d.c(new zb4(jc4Var2, b));
                    break;
                }
                break;
        }
    }
}
