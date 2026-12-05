// default package

import android.os.Build;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class af3 implements eq8 {
    public final /* synthetic */ lf3 a;
    public final /* synthetic */ gf3 b;

    public /* synthetic */ af3(lf3 lf3Var, gf3 gf3Var) {
        this.a = lf3Var;
        this.b = gf3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // eq8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        sva svaVar;
        mr4 mr4Var = (mr4) obj;
        lf3 lf3Var = this.a;
        lf3Var.getClass();
        if (this.b.A0 && ((bool = lf3Var.k) == null || !bool.booleanValue())) {
            int i = mr4Var.N;
            if (i != -1 && i > 2) {
                String str = mr4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                sva svaVar2 = lf3Var.i;
                                if (svaVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (svaVar = lf3Var.i) == null || !svaVar.b || !svaVar.c() || !lf3Var.i.d() || !lf3Var.i.a(lf3Var.j, mr4Var)) {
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
