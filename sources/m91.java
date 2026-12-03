// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ja1 b;

    public /* synthetic */ m91(ja1 ja1Var, byte b) {
        this.a = b;
        this.b = ja1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ja1 ja1Var = this.b;
        switch (b) {
            case 0:
                ja1Var.l0(false);
                break;
            default:
                ja1Var.c0();
                break;
        }
    }
}
