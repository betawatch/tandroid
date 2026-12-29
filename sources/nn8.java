// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rn8 b;

    public /* synthetic */ nn8(rn8 rn8Var, byte b) {
        this.a = b;
        this.b = rn8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rn8 rn8Var = this.b;
        switch (b) {
            case 0:
                rn8Var.c();
                break;
            default:
                rn8Var.e();
                break;
        }
    }
}
