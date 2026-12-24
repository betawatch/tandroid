// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n09 b;

    public /* synthetic */ k09(n09 n09Var, byte b) {
        this.a = b;
        this.b = n09Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n09 n09Var = this.b;
        switch (b) {
            case 0:
                n09Var.a(true);
                break;
            default:
                n09Var.d();
                break;
        }
    }
}
