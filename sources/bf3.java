// default package

import android.os.Build;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class bf3 implements vo8 {
    public final /* synthetic */ mf3 a;
    public final /* synthetic */ hf3 b;

    public /* synthetic */ bf3(mf3 mf3Var, hf3 hf3Var) {
        this.a = mf3Var;
        this.b = hf3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // vo8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        fua fuaVar;
        er4 er4Var = (er4) obj;
        mf3 mf3Var = this.a;
        mf3Var.getClass();
        if (this.b.A0 && ((bool = mf3Var.k) == null || !bool.booleanValue())) {
            int i = er4Var.N;
            if (i != -1 && i > 2) {
                String str = er4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                fua fuaVar2 = mf3Var.i;
                                if (fuaVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (fuaVar = mf3Var.i) == null || !fuaVar.b || !fuaVar.c() || !mf3Var.i.d() || !mf3Var.i.a(mf3Var.j, er4Var)) {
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
