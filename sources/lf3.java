// default package

import android.os.Build;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class lf3 implements qr8 {
    public final /* synthetic */ vf3 a;
    public final /* synthetic */ qf3 b;

    public /* synthetic */ lf3(vf3 vf3Var, qf3 qf3Var) {
        this.a = vf3Var;
        this.b = qf3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // qr8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        wwa wwaVar;
        ur4 ur4Var = (ur4) obj;
        vf3 vf3Var = this.a;
        vf3Var.getClass();
        if (this.b.A0 && ((bool = vf3Var.k) == null || !bool.booleanValue())) {
            int i = ur4Var.N;
            if (i != -1 && i > 2) {
                String str = ur4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                wwa wwaVar2 = vf3Var.i;
                                if (wwaVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (wwaVar = vf3Var.i) == null || !wwaVar.b || !wwaVar.c() || !vf3Var.i.d() || !vf3Var.i.a(vf3Var.j, ur4Var)) {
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
