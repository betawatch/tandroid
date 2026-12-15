// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c36 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ b36(c36 c36Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = c36Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        c36 c36Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new b36(c36Var, z2, z, (byte) 1));
                break;
            default:
                c36Var.setJoinRequest(z2);
                c36Var.setJoinToSend(z);
                break;
        }
    }
}
