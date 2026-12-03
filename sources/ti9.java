// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi9 b;

    public /* synthetic */ ti9(wi9 wi9Var, byte b) {
        this.a = b;
        this.b = wi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wi9 wi9Var = this.b;
        switch (b) {
            case 0:
                pi9 pi9Var = wi9Var.c;
                if (!pi9Var.k.isEmpty()) {
                    pi9Var.k.clear();
                    pi9Var.p();
                    break;
                }
                break;
            case 1:
                pi9 pi9Var2 = wi9Var.c;
                if (!pi9Var2.l.isEmpty()) {
                    pi9Var2.l.clear();
                    pi9Var2.p();
                    break;
                }
                break;
            case 2:
                pi9 pi9Var3 = wi9Var.c;
                if (!pi9Var3.m.isEmpty()) {
                    pi9Var3.m.clear();
                    pi9Var3.p();
                    break;
                }
                break;
            case 3:
                wi9Var.c.t(oi9.a);
                break;
            case 4:
                wi9Var.c.t(oi9.b);
                break;
            default:
                wi9Var.c.t(oi9.c);
                break;
        }
    }
}
