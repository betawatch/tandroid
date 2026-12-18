// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class em4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn4 b;

    public /* synthetic */ em4(bn4 bn4Var, byte b) {
        this.a = b;
        this.b = bn4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bn4 bn4Var = this.b;
        switch (b) {
            case 0:
                bn4Var.w0();
                break;
            default:
                bn4Var.v0();
                break;
        }
    }
}
