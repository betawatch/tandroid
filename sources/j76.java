// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m76 b;

    public /* synthetic */ j76(m76 m76Var, byte b) {
        this.a = b;
        this.b = m76Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m76 m76Var = this.b;
        switch (b) {
            case 0:
                m76Var.b();
                break;
            case 1:
                m76Var.v(new szf(), false);
                break;
            default:
                m76Var.c();
                break;
        }
    }
}
