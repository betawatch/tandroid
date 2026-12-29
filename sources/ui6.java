// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ui6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fj6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ui6(fj6 fj6Var, int i, byte b) {
        this.a = b;
        this.b = fj6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fj6 fj6Var = this.b;
        switch (b) {
            case 0:
                fj6Var.P = false;
                fj6Var.j(i);
                break;
            case 1:
                fj6Var.P = false;
                fj6Var.j(i);
                break;
            case 2:
                fj6Var.Z0(i, null, true, null);
                break;
            default:
                fj6Var.Z0(i, null, true, null);
                break;
        }
    }
}
