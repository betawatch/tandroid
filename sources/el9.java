// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class el9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hl9 b;

    public /* synthetic */ el9(hl9 hl9Var, byte b) {
        this.a = b;
        this.b = hl9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hl9 hl9Var = this.b;
        switch (b) {
            case 0:
                al9 al9Var = hl9Var.c;
                if (!al9Var.k.isEmpty()) {
                    al9Var.k.clear();
                    al9Var.s();
                    break;
                }
                break;
            case 1:
                al9 al9Var2 = hl9Var.c;
                if (!al9Var2.l.isEmpty()) {
                    al9Var2.l.clear();
                    al9Var2.s();
                    break;
                }
                break;
            case 2:
                al9 al9Var3 = hl9Var.c;
                if (!al9Var3.m.isEmpty()) {
                    al9Var3.m.clear();
                    al9Var3.s();
                    break;
                }
                break;
            case 3:
                al9 al9Var4 = hl9Var.c;
                zk9 zk9Var = al9Var4.q;
                zk9 zk9Var2 = zk9.c;
                if (zk9Var != zk9Var2) {
                    al9Var4.q = zk9Var2;
                    al9Var4.s();
                    break;
                }
                break;
            case 4:
                al9 al9Var5 = hl9Var.c;
                zk9 zk9Var3 = al9Var5.q;
                zk9 zk9Var4 = zk9.d;
                if (zk9Var3 != zk9Var4) {
                    al9Var5.q = zk9Var4;
                    al9Var5.s();
                    break;
                }
                break;
            default:
                al9 al9Var6 = hl9Var.c;
                zk9 zk9Var5 = al9Var6.q;
                zk9 zk9Var6 = zk9.e;
                if (zk9Var5 != zk9Var6) {
                    al9Var6.q = zk9Var6;
                    al9Var6.s();
                    break;
                }
                break;
        }
    }
}
