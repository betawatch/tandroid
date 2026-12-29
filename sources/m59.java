// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class m59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p59 b;
    public final /* synthetic */ int c;

    public /* synthetic */ m59(p59 p59Var, int i, byte b) {
        this.a = b;
        this.b = p59Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        p59 p59Var = this.b;
        switch (b) {
            case 0:
                p59Var.b.f(i, p59Var.d.i(i));
                break;
            default:
                p59Var.b.f(i, p59Var.d.i(i));
                break;
        }
    }
}
