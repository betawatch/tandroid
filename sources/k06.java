// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k06 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l06 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ k06(l06 l06Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = l06Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        l06 l06Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new k06(l06Var, z2, z, (byte) 1));
                break;
            default:
                l06Var.setJoinRequest(z2);
                l06Var.setJoinToSend(z);
                break;
        }
    }
}
