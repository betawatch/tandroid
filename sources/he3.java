// default package

import android.os.Build;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class he3 implements go8 {
    public final /* synthetic */ se3 a;
    public final /* synthetic */ ne3 b;

    public /* synthetic */ he3(se3 se3Var, ne3 ne3Var) {
        this.a = se3Var;
        this.b = ne3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // go8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        mta mtaVar;
        jq4 jq4Var = (jq4) obj;
        se3 se3Var = this.a;
        se3Var.getClass();
        if (this.b.A0 && ((bool = se3Var.k) == null || !bool.booleanValue())) {
            int i = jq4Var.N;
            if (i != -1 && i > 2) {
                String str = jq4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                mta mtaVar2 = se3Var.i;
                                if (mtaVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (mtaVar = se3Var.i) == null || !mtaVar.b || !mtaVar.c() || !se3Var.i.d() || !se3Var.i.a(se3Var.j, jq4Var)) {
                                return false;
                            }
                            break;
                    }
                }
                if (Build.VERSION.SDK_INT >= 32) {
                }
                return false;
            }
        }
        return true;
    }
}
