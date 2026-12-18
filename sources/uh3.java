// default package

import android.os.Build;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class uh3 implements dz8 {
    public final /* synthetic */ fi3 a;
    public final /* synthetic */ ai3 b;

    public /* synthetic */ uh3(fi3 fi3Var, ai3 ai3Var) {
        this.a = fi3Var;
        this.b = ai3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // dz8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        b6b b6bVar;
        ew4 ew4Var = (ew4) obj;
        fi3 fi3Var = this.a;
        fi3Var.getClass();
        if (this.b.A0 && ((bool = fi3Var.k) == null || !bool.booleanValue())) {
            int i = ew4Var.N;
            if (i != -1 && i > 2) {
                String str = ew4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                b6b b6bVar2 = fi3Var.i;
                                if (b6bVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (b6bVar = fi3Var.i) == null || !b6bVar.b || !b6bVar.c() || !fi3Var.i.d() || !fi3Var.i.a(fi3Var.j, ew4Var)) {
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
