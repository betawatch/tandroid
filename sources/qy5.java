// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qy5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ry5 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ qy5(ry5 ry5Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = ry5Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        ry5 ry5Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new qy5(ry5Var, z2, z, (byte) 1));
                break;
            default:
                ry5Var.setJoinRequest(z2);
                ry5Var.setJoinToSend(z);
                break;
        }
    }
}
