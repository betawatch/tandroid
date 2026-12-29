// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class v1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ g35 c;

    public /* synthetic */ v1b(v4b v4bVar, g35 g35Var, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = g35Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g35 g35Var = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                if (g35Var != null) {
                    g35Var.dismiss();
                    v4bVar.P0 = true;
                }
                v4bVar.dismiss();
                break;
            default:
                if (g35Var != null) {
                    g35Var.dismiss();
                    v4bVar.P0 = true;
                }
                v4bVar.dismiss();
                break;
        }
    }
}
