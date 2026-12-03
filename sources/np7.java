// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class np7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up7 b;

    public /* synthetic */ np7(up7 up7Var, byte b) {
        this.a = b;
        this.b = up7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        up7 up7Var = this.b;
        switch (b) {
            case 0:
                pl.v1(up7Var.h1);
                break;
            default:
                pl.G3(up7Var.i1.getEditText());
                break;
        }
    }
}
