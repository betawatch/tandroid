// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ae4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fe4 b;

    public /* synthetic */ ae4(fe4 fe4Var, byte b) {
        this.a = b;
        this.b = fe4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        fe4 fe4Var = this.b;
        switch (b) {
            case 0:
                fe4Var.a0 = false;
                fe4Var.W = true;
                fe4Var.h();
                break;
            default:
                fe4Var.post(new ae4(fe4Var, b2));
                break;
        }
    }
}
