// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ot8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rt8 b;

    public /* synthetic */ ot8(rt8 rt8Var, byte b) {
        this.a = b;
        this.b = rt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rt8 rt8Var = this.b;
        switch (b) {
            case 0:
                rt8Var.a(true);
                break;
            default:
                rt8Var.d();
                break;
        }
    }
}
