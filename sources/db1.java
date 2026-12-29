// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class db1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fb1 b;

    public /* synthetic */ db1(fb1 fb1Var, byte b) {
        this.a = b;
        this.b = fb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fb1 fb1Var = this.b;
        switch (b) {
            case 0:
                fb1Var.x = false;
                fb1Var.c();
                break;
            default:
                fb1Var.a.setVisibility(4);
                break;
        }
    }
}
