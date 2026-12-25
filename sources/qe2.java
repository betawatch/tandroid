// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qe2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ qe2(re2 re2Var, String str, byte b) {
        this.a = b;
        this.b = re2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                re2 re2Var = this.b;
                String str = this.c;
                re2Var.getClass();
                cn.g3(new qe2(re2Var, str, (byte) 1));
                break;
            default:
                re2 re2Var2 = this.b;
                String str2 = this.c;
                re2Var2.f = null;
                Utilities.g.b(new hr1(re2Var2, str2, new ArrayList(re2Var2.h.w), (byte) 15));
                break;
        }
    }
}
