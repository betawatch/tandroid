// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                kzf kzfVar = em0Var.c;
                if (kzfVar == null) {
                    kzfVar = new bm0();
                    em0Var.c = kzfVar;
                }
                kzfVar.b();
                break;
            default:
                tl0Var.p0.u = false;
                break;
        }
    }
}
