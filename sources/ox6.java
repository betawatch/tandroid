// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ox6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ ox6(zz6 zz6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = zz6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        zz6 zz6Var = this.b;
        switch (b) {
            case 0:
                zz6Var.u0[z ? 1 : 0] = i;
                break;
            default:
                zz6Var.A0[z ? 1 : 0] = false;
                zz6Var.B0[z ? 1 : 0] = true;
                zz6Var.u0[z ? 1 : 0] = i;
                break;
        }
    }
}
