// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k72 b;
    public final /* synthetic */ bv5 c;

    public /* synthetic */ c72(k72 k72Var, bv5 bv5Var, byte b) {
        this.a = b;
        this.b = k72Var;
        this.c = bv5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bv5 bv5Var = this.c;
        k72 k72Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((pp2) bv5Var).x();
                } catch (Exception unused) {
                }
                cm.f3(new c72(k72Var, bv5Var, (byte) 1));
                break;
            default:
                k72Var.i0(bv5Var);
                break;
        }
    }
}
