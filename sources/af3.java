// default package

import android.os.Build;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class af3 implements uo8 {
    public final /* synthetic */ lf3 a;
    public final /* synthetic */ gf3 b;

    public /* synthetic */ af3(lf3 lf3Var, gf3 gf3Var) {
        this.a = lf3Var;
        this.b = gf3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // uo8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        eua euaVar;
        cr4 cr4Var = (cr4) obj;
        lf3 lf3Var = this.a;
        lf3Var.getClass();
        if (this.b.A0 && ((bool = lf3Var.k) == null || !bool.booleanValue())) {
            int i = cr4Var.N;
            if (i != -1 && i > 2) {
                String str = cr4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                eua euaVar2 = lf3Var.i;
                                if (euaVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (euaVar = lf3Var.i) == null || !euaVar.b || !euaVar.c() || !lf3Var.i.d() || !lf3Var.i.a(lf3Var.j, cr4Var)) {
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
