// default package

import android.os.Build;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nd3 implements an8 {
    public final /* synthetic */ xd3 a;
    public final /* synthetic */ sd3 b;

    public /* synthetic */ nd3(xd3 xd3Var, sd3 sd3Var) {
        this.a = xd3Var;
        this.b = sd3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // an8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        hsa hsaVar;
        np4 np4Var = (np4) obj;
        xd3 xd3Var = this.a;
        xd3Var.getClass();
        if (this.b.A0 && ((bool = xd3Var.k) == null || !bool.booleanValue())) {
            int i = np4Var.N;
            if (i != -1 && i > 2) {
                String str = np4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                hsa hsaVar2 = xd3Var.i;
                                if (hsaVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (hsaVar = xd3Var.i) == null || !hsaVar.b || !hsaVar.c() || !xd3Var.i.d() || !xd3Var.i.a(xd3Var.j, np4Var)) {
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
