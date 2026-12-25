// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class l96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m96 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ l96(m96 m96Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = m96Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        m96 m96Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new l96(m96Var, z2, z, (byte) 1));
                break;
            default:
                m96Var.setJoinRequest(z2);
                m96Var.setJoinToSend(z);
                break;
        }
    }
}
