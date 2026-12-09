// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lc2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ kc2(lc2 lc2Var, String str, byte b) {
        this.a = b;
        this.b = lc2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                lc2 lc2Var = this.b;
                String str = this.c;
                lc2Var.getClass();
                bm.f3(new kc2(lc2Var, str, (byte) 1));
                break;
            default:
                lc2 lc2Var2 = this.b;
                String str2 = this.c;
                lc2Var2.f = null;
                Utilities.g.b(new yo1(lc2Var2, str2, new ArrayList(lc2Var2.h.w), (byte) 17));
                break;
        }
    }
}
