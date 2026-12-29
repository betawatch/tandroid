// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class m57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d67 b;

    public /* synthetic */ m57(d67 d67Var, byte b) {
        this.a = b;
        this.b = d67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d67 d67Var = this.b;
        switch (b) {
            case 0:
                d67Var.m0(new m57(d67Var, (byte) 1));
                break;
            default:
                d67Var.p0();
                break;
        }
    }
}
