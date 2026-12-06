// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk9 b;
    public final /* synthetic */ mhc[] c;
    public final /* synthetic */ sy5 d;

    public /* synthetic */ kj9(pk9 pk9Var, mhc[] mhcVarArr, sy5 sy5Var, byte b) {
        this.a = b;
        this.b = pk9Var;
        this.c = mhcVarArr;
        this.d = sy5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sy5 sy5Var = this.d;
        mhc[] mhcVarArr = this.c;
        pk9 pk9Var = this.b;
        switch (b) {
            case 0:
                gk9 gk9Var = pk9Var.e;
                if (!gk9Var.l.isEmpty()) {
                    gk9Var.l.clear();
                    gk9Var.p();
                    mhc mhcVar = mhcVarArr[0];
                    if (mhcVar != null) {
                        mhcVar.h3.O(true);
                    }
                    sy5Var.G0 = true;
                    break;
                }
                break;
            case 1:
                gk9 gk9Var2 = pk9Var.e;
                if (!gk9Var2.k.isEmpty()) {
                    gk9Var2.k.clear();
                    gk9Var2.p();
                    mhc mhcVar2 = mhcVarArr[0];
                    if (mhcVar2 != null) {
                        mhcVar2.h3.O(true);
                    }
                    sy5Var.G0 = true;
                    break;
                }
                break;
            default:
                gk9 gk9Var3 = pk9Var.e;
                if (!gk9Var3.m.isEmpty()) {
                    gk9Var3.m.clear();
                    gk9Var3.p();
                    mhc mhcVar3 = mhcVarArr[0];
                    if (mhcVar3 != null) {
                        mhcVar3.h3.O(true);
                    }
                    sy5Var.G0 = true;
                    break;
                }
                break;
        }
    }
}
