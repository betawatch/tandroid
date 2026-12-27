// default package

import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class qi3 implements n09 {
    public final /* synthetic */ bj3 a;
    public final /* synthetic */ wi3 b;

    public /* synthetic */ qi3(bj3 bj3Var, wi3 wi3Var) {
        this.a = bj3Var;
        this.b = wi3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // n09
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        q7b q7bVar;
        cx4 cx4Var = (cx4) obj;
        bj3 bj3Var = this.a;
        bj3Var.getClass();
        if (this.b.A0 && ((bool = bj3Var.k) == null || !bool.booleanValue())) {
            int i = cx4Var.N;
            if (i != -1 && i > 2) {
                String str = cx4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                q7b q7bVar2 = bj3Var.i;
                                if (q7bVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (q7bVar = bj3Var.i) == null || !q7bVar.b || !q7bVar.c() || !bj3Var.i.d() || !bj3Var.i.a(bj3Var.j, cx4Var)) {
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
