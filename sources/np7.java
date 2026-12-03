// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
