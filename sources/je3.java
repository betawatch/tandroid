// default package

import android.os.Build;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class je3 implements bm8 {
    public final /* synthetic */ ue3 a;
    public final /* synthetic */ pe3 b;

    public /* synthetic */ je3(ue3 ue3Var, pe3 pe3Var) {
        this.a = ue3Var;
        this.b = pe3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // bm8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        ira iraVar;
        np4 np4Var = (np4) obj;
        ue3 ue3Var = this.a;
        ue3Var.getClass();
        if (this.b.A0 && ((bool = ue3Var.k) == null || !bool.booleanValue())) {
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
                                ira iraVar2 = ue3Var.i;
                                if (iraVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (iraVar = ue3Var.i) == null || !iraVar.b || !iraVar.c() || !ue3Var.i.d() || !ue3Var.i.a(ue3Var.j, np4Var)) {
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
