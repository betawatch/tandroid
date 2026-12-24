// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class k37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x57 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ k37(x57 x57Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = x57Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        x57 x57Var = this.b;
        switch (b) {
            case 0:
                x57Var.u0[z ? 1 : 0] = i;
                break;
            default:
                x57Var.A0[z ? 1 : 0] = false;
                x57Var.B0[z ? 1 : 0] = true;
                x57Var.u0[z ? 1 : 0] = i;
                break;
        }
    }
}
