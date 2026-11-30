// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class se9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf9 b;
    public final /* synthetic */ hcc[] c;
    public final /* synthetic */ gv5 d;

    public /* synthetic */ se9(xf9 xf9Var, hcc[] hccVarArr, gv5 gv5Var, byte b) {
        this.a = b;
        this.b = xf9Var;
        this.c = hccVarArr;
        this.d = gv5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gv5 gv5Var = this.d;
        hcc[] hccVarArr = this.c;
        xf9 xf9Var = this.b;
        switch (b) {
            case 0:
                of9 of9Var = xf9Var.e;
                if (!of9Var.l.isEmpty()) {
                    of9Var.l.clear();
                    of9Var.p();
                    hcc hccVar = hccVarArr[0];
                    if (hccVar != null) {
                        hccVar.g3.O(true);
                    }
                    gv5Var.y0 = true;
                    break;
                }
                break;
            case 1:
                of9 of9Var2 = xf9Var.e;
                if (!of9Var2.k.isEmpty()) {
                    of9Var2.k.clear();
                    of9Var2.p();
                    hcc hccVar2 = hccVarArr[0];
                    if (hccVar2 != null) {
                        hccVar2.g3.O(true);
                    }
                    gv5Var.y0 = true;
                    break;
                }
                break;
            default:
                of9 of9Var3 = xf9Var.e;
                if (!of9Var3.m.isEmpty()) {
                    of9Var3.m.clear();
                    of9Var3.p();
                    hcc hccVar3 = hccVarArr[0];
                    if (hccVar3 != null) {
                        hccVar3.g3.O(true);
                    }
                    gv5Var.y0 = true;
                    break;
                }
                break;
        }
    }
}
