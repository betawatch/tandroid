// default package

import android.os.Build;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class jf3 implements gr8 {
    public final /* synthetic */ uf3 a;
    public final /* synthetic */ pf3 b;

    public /* synthetic */ jf3(uf3 uf3Var, pf3 pf3Var) {
        this.a = uf3Var;
        this.b = pf3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // gr8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        qwa qwaVar;
        sr4 sr4Var = (sr4) obj;
        uf3 uf3Var = this.a;
        uf3Var.getClass();
        if (this.b.A0 && ((bool = uf3Var.k) == null || !bool.booleanValue())) {
            int i = sr4Var.N;
            if (i != -1 && i > 2) {
                String str = sr4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                qwa qwaVar2 = uf3Var.i;
                                if (qwaVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (qwaVar = uf3Var.i) == null || !qwaVar.b || !qwaVar.c() || !uf3Var.i.d() || !uf3Var.i.a(uf3Var.j, sr4Var)) {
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
