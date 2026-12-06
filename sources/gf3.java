// default package

import android.os.Build;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class gf3 implements lq8 {
    public final /* synthetic */ rf3 a;
    public final /* synthetic */ mf3 b;

    public /* synthetic */ gf3(rf3 rf3Var, mf3 mf3Var) {
        this.a = rf3Var;
        this.b = mf3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // lq8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        awa awaVar;
        or4 or4Var = (or4) obj;
        rf3 rf3Var = this.a;
        rf3Var.getClass();
        if (this.b.A0 && ((bool = rf3Var.k) == null || !bool.booleanValue())) {
            int i = or4Var.N;
            if (i != -1 && i > 2) {
                String str = or4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                awa awaVar2 = rf3Var.i;
                                if (awaVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (awaVar = rf3Var.i) == null || !awaVar.b || !awaVar.c() || !rf3Var.i.d() || !rf3Var.i.a(rf3Var.j, or4Var)) {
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
