// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kl0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tl0 b;

    public /* synthetic */ kl0(tl0 tl0Var, byte b) {
        this.a = b;
        this.b = tl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tl0 tl0Var = this.b;
        switch (b) {
            case 0:
                em0 em0Var = tl0Var.p0;
                v0g v0gVar = em0Var.c;
                if (v0gVar == null) {
                    v0gVar = new bm0();
                    em0Var.c = v0gVar;
                }
                v0gVar.b();
                break;
            default:
                tl0Var.p0.u = false;
                break;
        }
    }
}
