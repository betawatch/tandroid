// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i06 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k06 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ i06(k06 k06Var, boolean z, byte b) {
        this.a = b;
        this.b = k06Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        k06 k06Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new i06(k06Var, z, (byte) 1));
                break;
            default:
                k06Var.setJoinRequest(z);
                break;
        }
    }
}
