// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class ff6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qf6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ff6(qf6 qf6Var, int i, byte b) {
        this.a = b;
        this.b = qf6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qf6 qf6Var = this.b;
        switch (b) {
            case 0:
                qf6Var.P = false;
                qf6Var.j(i);
                break;
            case 1:
                qf6Var.P = false;
                qf6Var.j(i);
                break;
            case 2:
                qf6Var.Z0(i, null, true, null);
                break;
            default:
                qf6Var.Z0(i, null, true, null);
                break;
        }
    }
}
