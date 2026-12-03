// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ok6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ok6(wk6 wk6Var, int i, byte b) {
        this.a = b;
        this.b = wk6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wk6 wk6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new ok6(wk6Var, i, (byte) 1));
                break;
            case 1:
                wk6Var.z(i);
                break;
            default:
                wk6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
