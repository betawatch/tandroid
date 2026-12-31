// default package

import android.os.Build;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class fe3 implements xo8 {
    public final /* synthetic */ qe3 a;
    public final /* synthetic */ le3 b;

    public /* synthetic */ fe3(qe3 qe3Var, le3 le3Var) {
        this.a = qe3Var;
        this.b = le3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // xo8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        rra rraVar;
        qq4 qq4Var = (qq4) obj;
        qe3 qe3Var = this.a;
        qe3Var.getClass();
        if (this.b.A0 && ((bool = qe3Var.k) == null || !bool.booleanValue())) {
            int i = qq4Var.N;
            if (i != -1 && i > 2) {
                String str = qq4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                rra rraVar2 = qe3Var.i;
                                if (rraVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (rraVar = qe3Var.i) == null || !rraVar.b || !rraVar.c() || !qe3Var.i.d() || !qe3Var.i.a(qe3Var.j, qq4Var)) {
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
