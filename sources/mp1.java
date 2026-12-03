// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oz b;

    public /* synthetic */ mp1(oz ozVar, byte b) {
        this.a = b;
        this.b = ozVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oz ozVar = this.b;
        switch (b) {
            case 0:
                ol.F3(ozVar);
                break;
            default:
                dm8 dm8Var = (dm8) ozVar.g2;
                ld2 ld2Var = dm8Var.n;
                if (ld2Var != null && ld2Var.getDelegate() != null) {
                    dm8Var.n.getDelegate().l1(dm8Var.n, false);
                    break;
                }
                break;
        }
    }
}
