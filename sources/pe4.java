// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class pe4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ze4 b;
    public final /* synthetic */ String c;

    public /* synthetic */ pe4(ze4 ze4Var, String str, byte b) {
        this.a = b;
        this.b = ze4Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 7;
        switch (this.a) {
            case 0:
                ze4 ze4Var = this.b;
                je4 je4Var = (je4) ze4Var.w.remove(this.c);
                if (je4Var != null && ((ArrayList) je4Var.e1.d).remove(je4Var)) {
                    Utilities.d.b(new zd4(je4Var, b));
                    break;
                }
                break;
            default:
                ze4 ze4Var2 = this.b;
                je4 je4Var2 = (je4) ze4Var2.w.remove(this.c);
                if (je4Var2 != null && ((ArrayList) je4Var2.e1.d).remove(je4Var2)) {
                    Utilities.d.b(new zd4(je4Var2, b));
                    break;
                }
                break;
        }
    }
}
