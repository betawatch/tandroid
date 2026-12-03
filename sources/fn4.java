// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kn4 b;
    public final /* synthetic */ bn9 c;

    public /* synthetic */ fn4(kn4 kn4Var, bn9 bn9Var, byte b) {
        this.a = b;
        this.b = kn4Var;
        this.c = bn9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bn9 bn9Var = this.c;
        kn4 kn4Var = this.b;
        kn4Var.getClass();
        switch (b) {
            case 0:
                pl.f3(new fn4(kn4Var, bn9Var, (byte) 1), 320L);
                break;
            default:
                bn9Var.a(new xl3(kn4Var, (byte) 9));
                break;
        }
    }
}
