// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m28 b;
    public final /* synthetic */ ey c;

    public /* synthetic */ k28(m28 m28Var, ey eyVar, byte b) {
        this.a = b;
        this.b = m28Var;
        this.c = eyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ey eyVar = this.c;
        m28 m28Var = this.b;
        switch (b) {
            case 0:
                m28Var.p(eyVar, true);
                break;
            default:
                m28Var.f.f(new k28(m28Var, eyVar, (byte) 0));
                break;
        }
    }
}
