// default package

import android.os.Build;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class he3 implements fo8 {
    public final /* synthetic */ se3 a;
    public final /* synthetic */ ne3 b;

    public /* synthetic */ he3(se3 se3Var, ne3 ne3Var) {
        this.a = se3Var;
        this.b = ne3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // fo8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        lta ltaVar;
        kq4 kq4Var = (kq4) obj;
        se3 se3Var = this.a;
        se3Var.getClass();
        if (this.b.A0 && ((bool = se3Var.k) == null || !bool.booleanValue())) {
            int i = kq4Var.N;
            if (i != -1 && i > 2) {
                String str = kq4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                lta ltaVar2 = se3Var.i;
                                if (ltaVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (ltaVar = se3Var.i) == null || !ltaVar.b || !ltaVar.c() || !se3Var.i.d() || !se3Var.i.a(se3Var.j, kq4Var)) {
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
