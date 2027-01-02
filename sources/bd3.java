// default package

import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class bd3 implements xl8 {
    public final /* synthetic */ md3 a;
    public final /* synthetic */ hd3 b;

    public /* synthetic */ bd3(md3 md3Var, hd3 hd3Var) {
        this.a = md3Var;
        this.b = hd3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r7.b != false) goto L37;
     */
    @Override // xl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean apply(Object obj) {
        Boolean bool;
        vma vmaVar;
        wo4 wo4Var = (wo4) obj;
        md3 md3Var = this.a;
        md3Var.getClass();
        if (this.b.A0 && ((bool = md3Var.k) == null || !bool.booleanValue())) {
            int i = wo4Var.N;
            if (i != -1 && i > 2) {
                String str = wo4Var.t;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32) {
                                vma vmaVar2 = md3Var.i;
                                if (vmaVar2 != null) {
                                    break;
                                }
                            }
                            break;
                        default:
                            if (Build.VERSION.SDK_INT >= 32 || (vmaVar = md3Var.i) == null || !vmaVar.b || !vmaVar.c() || !md3Var.i.d() || !md3Var.i.a(md3Var.j, wo4Var)) {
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
