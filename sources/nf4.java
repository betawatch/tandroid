// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class nf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ nf4(xf4 xf4Var, String str, byte b) {
        this.a = b;
        this.b = xf4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                xf4 xf4Var = this.b;
                hf4 hf4Var = (hf4) xf4Var.w.remove(this.c);
                if (hf4Var != null && ((ArrayList) hf4Var.e1.d).remove(hf4Var)) {
                    Utilities.d.b(new xe4(hf4Var, b));
                    break;
                }
                break;
            default:
                xf4 xf4Var2 = this.b;
                hf4 hf4Var2 = (hf4) xf4Var2.w.remove(this.c);
                if (hf4Var2 != null && ((ArrayList) hf4Var2.e1.d).remove(hf4Var2)) {
                    Utilities.d.b(new xe4(hf4Var2, b));
                    break;
                }
                break;
        }
    }
}
