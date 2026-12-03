// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
