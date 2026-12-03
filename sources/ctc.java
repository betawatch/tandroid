// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ctc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ htc b;
    public final /* synthetic */ int c;

    public /* synthetic */ ctc(htc htcVar, int i, byte b) {
        this.a = b;
        this.b = htcVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        htc htcVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new ctc(htcVar, i, (byte) 2));
                break;
            case 1:
                pl.e3(new ctc(htcVar, i, (byte) 3));
                break;
            case 2:
                htcVar.c(i);
                break;
            default:
                htcVar.a(i);
                break;
        }
    }
}
