// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qz5 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ oz5(qz5 qz5Var, boolean z, byte b) {
        this.a = b;
        this.b = qz5Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        qz5 qz5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new oz5(qz5Var, z, (byte) 1));
                break;
            default:
                qz5Var.setJoinRequest(z);
                break;
        }
    }
}
