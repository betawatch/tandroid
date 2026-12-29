// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qt7 b;

    public /* synthetic */ lt7(qt7 qt7Var, byte b) {
        this.a = b;
        this.b = qt7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qt7 qt7Var = this.b;
        switch (b) {
            case 0:
                nm.x1(qt7Var.k1);
                break;
            default:
                nm.J3(qt7Var.l1.getEditText());
                break;
        }
    }
}
