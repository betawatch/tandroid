// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ txc b;
    public final /* synthetic */ int c;

    public /* synthetic */ oxc(txc txcVar, int i, byte b) {
        this.a = b;
        this.b = txcVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        txc txcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new oxc(txcVar, i, (byte) 2));
                break;
            case 1:
                bm.f3(new oxc(txcVar, i, (byte) 3));
                break;
            case 2:
                txcVar.c(i);
                break;
            default:
                txcVar.a(i);
                break;
        }
    }
}
