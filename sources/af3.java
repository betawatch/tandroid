// default package

import android.os.Build;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class af3 implements vo8 {
    public final /* synthetic */ lf3 a;
    public final /* synthetic */ gf3 b;

    public /* synthetic */ af3(lf3 lf3Var, gf3 gf3Var) {
        this.a = lf3Var;
        this.b = gf3Var;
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
        dr4 dr4Var = (dr4) obj;
        lf3 lf3Var = this.a;
        lf3Var.getClass();
        if (this.b.A0 && ((bool = lf3Var.k) == null || !bool.booleanValue())) {
            int i = dr4Var.N;
            if (i != -1 && i > 2) {
                String str = dr4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                fua fuaVar2 = lf3Var.i;
                                if (fuaVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (fuaVar = lf3Var.i) == null || !fuaVar.b || !fuaVar.c() || !lf3Var.i.d() || !lf3Var.i.a(lf3Var.j, dr4Var)) {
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
