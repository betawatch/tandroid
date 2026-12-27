// default package

import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class pi3 implements nz8 {
    public final /* synthetic */ aj3 a;
    public final /* synthetic */ vi3 b;

    public /* synthetic */ pi3(aj3 aj3Var, vi3 vi3Var) {
        this.a = aj3Var;
        this.b = vi3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // nz8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        r6b r6bVar;
        bx4 bx4Var = (bx4) obj;
        aj3 aj3Var = this.a;
        aj3Var.getClass();
        if (this.b.A0 && ((bool = aj3Var.k) == null || !bool.booleanValue())) {
            int i = bx4Var.N;
            if (i != -1 && i > 2) {
                String str = bx4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                r6b r6bVar2 = aj3Var.i;
                                if (r6bVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (r6bVar = aj3Var.i) == null || !r6bVar.b || !r6bVar.c() || !aj3Var.i.d() || !aj3Var.i.a(aj3Var.j, bx4Var)) {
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
