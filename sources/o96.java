// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p96 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ o96(p96 p96Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = p96Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        p96 p96Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new o96(p96Var, z2, z, (byte) 1));
                break;
            default:
                p96Var.setJoinRequest(z2);
                p96Var.setJoinToSend(z);
                break;
        }
    }
}
