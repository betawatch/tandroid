// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz5 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ oz5(pz5 pz5Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = pz5Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        pz5 pz5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new oz5(pz5Var, z2, z, (byte) 1));
                break;
            default:
                pz5Var.setJoinRequest(z2);
                pz5Var.setJoinToSend(z);
                break;
        }
    }
}
