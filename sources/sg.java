// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni7 b;

    public /* synthetic */ sg(ni7 ni7Var, byte b) {
        this.a = b;
        this.b = ni7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ni7 ni7Var = this.b;
        switch (b) {
            case 0:
                ni7Var.s(false);
                break;
            case 1:
                ni7Var.s(false);
                break;
            default:
                ni7Var.s(true);
                break;
        }
    }
}
