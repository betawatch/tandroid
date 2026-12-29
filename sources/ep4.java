// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ep4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp4 b;
    public final /* synthetic */ fq9 c;

    public /* synthetic */ ep4(jp4 jp4Var, fq9 fq9Var, byte b) {
        this.a = b;
        this.b = jp4Var;
        this.c = fq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fq9 fq9Var = this.c;
        jp4 jp4Var = this.b;
        jp4Var.getClass();
        switch (b) {
            case 0:
                nm.i3(new ep4(jp4Var, fq9Var, (byte) 1), 320L);
                break;
            default:
                fq9Var.a(new fn3(jp4Var, (byte) 9));
                break;
        }
    }
}
