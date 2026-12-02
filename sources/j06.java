// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j06 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k06 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ j06(k06 k06Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = k06Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        k06 k06Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new j06(k06Var, z2, z, (byte) 1));
                break;
            default:
                k06Var.setJoinRequest(z2);
                k06Var.setJoinToSend(z);
                break;
        }
    }
}
