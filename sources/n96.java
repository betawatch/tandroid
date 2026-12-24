// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p96 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ n96(p96 p96Var, boolean z, byte b) {
        this.a = b;
        this.b = p96Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        p96 p96Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new n96(p96Var, z, (byte) 1));
                break;
            default:
                p96Var.setJoinRequest(z);
                break;
        }
    }
}
