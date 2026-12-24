// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n36 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ m36(n36 n36Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = n36Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        n36 n36Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new m36(n36Var, z2, z, (byte) 1));
                break;
            default:
                n36Var.setJoinRequest(z2);
                n36Var.setJoinToSend(z);
                break;
        }
    }
}
