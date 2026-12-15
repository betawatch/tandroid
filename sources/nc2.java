// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oc2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ nc2(oc2 oc2Var, String str, byte b) {
        this.a = b;
        this.b = oc2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                oc2 oc2Var = this.b;
                String str = this.c;
                oc2Var.getClass();
                bm.f3(new nc2(oc2Var, str, (byte) 1));
                break;
            default:
                oc2 oc2Var2 = this.b;
                String str2 = this.c;
                oc2Var2.f = null;
                Utilities.g.b(new ip1(oc2Var2, str2, new ArrayList(oc2Var2.h.w), (byte) 14));
                break;
        }
    }
}
