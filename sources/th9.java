// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class th9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yi9 b;
    public final /* synthetic */ qfc[] c;
    public final /* synthetic */ dy5 d;

    public /* synthetic */ th9(yi9 yi9Var, qfc[] qfcVarArr, dy5 dy5Var, byte b) {
        this.a = b;
        this.b = yi9Var;
        this.c = qfcVarArr;
        this.d = dy5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dy5 dy5Var = this.d;
        qfc[] qfcVarArr = this.c;
        yi9 yi9Var = this.b;
        switch (b) {
            case 0:
                pi9 pi9Var = yi9Var.e;
                if (!pi9Var.l.isEmpty()) {
                    pi9Var.l.clear();
                    pi9Var.p();
                    qfc qfcVar = qfcVarArr[0];
                    if (qfcVar != null) {
                        qfcVar.g3.O(true);
                    }
                    dy5Var.y0 = true;
                    break;
                }
                break;
            case 1:
                pi9 pi9Var2 = yi9Var.e;
                if (!pi9Var2.k.isEmpty()) {
                    pi9Var2.k.clear();
                    pi9Var2.p();
                    qfc qfcVar2 = qfcVarArr[0];
                    if (qfcVar2 != null) {
                        qfcVar2.g3.O(true);
                    }
                    dy5Var.y0 = true;
                    break;
                }
                break;
            default:
                pi9 pi9Var3 = yi9Var.e;
                if (!pi9Var3.m.isEmpty()) {
                    pi9Var3.m.clear();
                    pi9Var3.p();
                    qfc qfcVar3 = qfcVarArr[0];
                    if (qfcVar3 != null) {
                        qfcVar3.g3.O(true);
                    }
                    dy5Var.y0 = true;
                    break;
                }
                break;
        }
    }
}
