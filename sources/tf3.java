// default package

import android.os.Build;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class tf3 implements cu8 {
    public final /* synthetic */ eg3 a;
    public final /* synthetic */ zf3 b;

    public /* synthetic */ tf3(eg3 eg3Var, zf3 zf3Var) {
        this.a = eg3Var;
        this.b = zf3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // cu8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        d0b d0bVar;
        is4 is4Var = (is4) obj;
        eg3 eg3Var = this.a;
        eg3Var.getClass();
        if (this.b.A0 && ((bool = eg3Var.k) == null || !bool.booleanValue())) {
            int i = is4Var.N;
            if (i != -1 && i > 2) {
                String str = is4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                d0b d0bVar2 = eg3Var.i;
                                if (d0bVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (d0bVar = eg3Var.i) == null || !d0bVar.b || !d0bVar.c() || !eg3Var.i.d() || !eg3Var.i.a(eg3Var.j, is4Var)) {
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
