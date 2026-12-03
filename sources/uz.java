// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e00 b;

    public /* synthetic */ uz(e00 e00Var, byte b) {
        this.a = b;
        this.b = e00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e00 e00Var = this.b;
        switch (b) {
            case 0:
                e00Var.onBackPressed();
                break;
            default:
                e00Var.V0();
                break;
        }
    }
}
