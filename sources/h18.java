// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c28 b;
    public final /* synthetic */ zu9 c;

    public /* synthetic */ h18(c28 c28Var, zu9 zu9Var, byte b) {
        this.a = b;
        this.b = c28Var;
        this.c = zu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zu9 zu9Var = this.c;
        c28 c28Var = this.b;
        switch (b) {
            case 0:
                c28Var.E0(zu9Var, true);
                break;
            default:
                c28Var.D0(zu9Var);
                break;
        }
    }
}
