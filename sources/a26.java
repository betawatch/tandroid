// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b26 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ a26(b26 b26Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = b26Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        b26 b26Var = this.b;
        switch (b) {
            case 0:
                am.f3(new a26(b26Var, z2, z, (byte) 1));
                break;
            default:
                b26Var.setJoinRequest(z2);
                b26Var.setJoinToSend(z);
                break;
        }
    }
}
