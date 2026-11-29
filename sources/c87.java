// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r87 b;

    public /* synthetic */ c87(r87 r87Var, byte b) {
        this.a = b;
        this.b = r87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        r87 r87Var = this.b;
        switch (b) {
            case 0:
                r87Var.l();
                break;
            case 1:
                r87Var.getClass();
                hsa.f(false);
                hsa hsaVar = r87Var.i0;
                if (hsaVar != null) {
                    hsaVar.b(r87Var.F);
                }
                hm.c3(new c87(r87Var, b2));
                break;
            case 2:
                hsa.f(false);
                hsa hsaVar2 = r87Var.i0;
                if (hsaVar2 != null) {
                    hsaVar2.b(r87Var.F);
                }
                hm.c3(new c87(r87Var, (byte) 3));
                break;
            default:
                r87Var.k();
                break;
        }
    }
}
