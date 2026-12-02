// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class dj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj0 b;

    public /* synthetic */ dj0(mj0 mj0Var, byte b) {
        this.a = b;
        this.b = mj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mj0 mj0Var = this.b;
        switch (b) {
            case 0:
                xj0 xj0Var = mj0Var.m0;
                wyd wydVar = xj0Var.c;
                if (wydVar == null) {
                    wydVar = new uj0();
                    xj0Var.c = wydVar;
                }
                wydVar.b();
                break;
            default:
                mj0Var.m0.u = false;
                break;
        }
    }
}
