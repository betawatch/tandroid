// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h86 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ f86(h86 h86Var, boolean z, byte b) {
        this.a = b;
        this.b = h86Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        h86 h86Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new f86(h86Var, z, (byte) 1));
                break;
            default:
                h86Var.setJoinRequest(z);
                break;
        }
    }
}
