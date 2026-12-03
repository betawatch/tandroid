// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ll7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nl7 b;

    public /* synthetic */ ll7(nl7 nl7Var, byte b) {
        this.a = b;
        this.b = nl7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nl7 nl7Var = this.b;
        switch (b) {
            case 0:
                nl7Var.z();
                break;
            case 1:
                nl7Var.a();
                break;
            default:
                nl7Var.o(true);
                break;
        }
    }
}
