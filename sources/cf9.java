// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg9 b;
    public final /* synthetic */ scc[] c;
    public final /* synthetic */ bw5 d;

    public /* synthetic */ cf9(hg9 hg9Var, scc[] sccVarArr, bw5 bw5Var, byte b) {
        this.a = b;
        this.b = hg9Var;
        this.c = sccVarArr;
        this.d = bw5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bw5 bw5Var = this.d;
        scc[] sccVarArr = this.c;
        hg9 hg9Var = this.b;
        switch (b) {
            case 0:
                yf9 yf9Var = hg9Var.e;
                if (!yf9Var.l.isEmpty()) {
                    yf9Var.l.clear();
                    yf9Var.p();
                    scc sccVar = sccVarArr[0];
                    if (sccVar != null) {
                        sccVar.g3.O(true);
                    }
                    bw5Var.t0 = true;
                    break;
                }
                break;
            case 1:
                yf9 yf9Var2 = hg9Var.e;
                if (!yf9Var2.k.isEmpty()) {
                    yf9Var2.k.clear();
                    yf9Var2.p();
                    scc sccVar2 = sccVarArr[0];
                    if (sccVar2 != null) {
                        sccVar2.g3.O(true);
                    }
                    bw5Var.t0 = true;
                    break;
                }
                break;
            default:
                yf9 yf9Var3 = hg9Var.e;
                if (!yf9Var3.m.isEmpty()) {
                    yf9Var3.m.clear();
                    yf9Var3.p();
                    scc sccVar3 = sccVarArr[0];
                    if (sccVar3 != null) {
                        sccVar3.g3.O(true);
                    }
                    bw5Var.t0 = true;
                    break;
                }
                break;
        }
    }
}
