// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ik4 b;

    public /* synthetic */ kj4(ik4 ik4Var, byte b) {
        this.a = b;
        this.b = ik4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ik4 ik4Var = this.b;
        switch (b) {
            case 0:
                ik4Var.x0();
                break;
            default:
                ik4Var.w0();
                break;
        }
    }
}
