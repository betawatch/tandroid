// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ti8 b;

    public /* synthetic */ pi8(ti8 ti8Var, byte b) {
        this.a = b;
        this.b = ti8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ti8 ti8Var = this.b;
        switch (b) {
            case 0:
                ti8Var.d();
                break;
            default:
                ti8Var.f();
                break;
        }
    }
}
