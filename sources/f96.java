// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h96 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ f96(h96 h96Var, boolean z, byte b) {
        this.a = b;
        this.b = h96Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        h96 h96Var = this.b;
        switch (b) {
            case 0:
                an.h3(new f96(h96Var, z, (byte) 1));
                break;
            default:
                h96Var.setJoinRequest(z);
                break;
        }
    }
}
