// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class k28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m28 b;
    public final /* synthetic */ dy c;

    public /* synthetic */ k28(m28 m28Var, dy dyVar, byte b) {
        this.a = b;
        this.b = m28Var;
        this.c = dyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dy dyVar = this.c;
        m28 m28Var = this.b;
        switch (b) {
            case 0:
                m28Var.p(dyVar, true);
                break;
            default:
                m28Var.f.f(new k28(m28Var, dyVar, (byte) 0));
                break;
        }
    }
}
