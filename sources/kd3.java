// default package

import android.os.Build;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class kd3 implements rl8 {
    public final /* synthetic */ ud3 a;
    public final /* synthetic */ pd3 b;

    public /* synthetic */ kd3(ud3 ud3Var, pd3 pd3Var) {
        this.a = ud3Var;
        this.b = pd3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // rl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        zqa zqaVar;
        ip4 ip4Var = (ip4) obj;
        ud3 ud3Var = this.a;
        ud3Var.getClass();
        if (this.b.A0 && ((bool = ud3Var.k) == null || !bool.booleanValue())) {
            int i = ip4Var.N;
            if (i != -1 && i > 2) {
                String str = ip4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                zqa zqaVar2 = ud3Var.i;
                                if (zqaVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (zqaVar = ud3Var.i) == null || !zqaVar.b || !zqaVar.c() || !ud3Var.i.d() || !ud3Var.i.a(ud3Var.j, ip4Var)) {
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
