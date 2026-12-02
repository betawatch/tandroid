// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qo0 b;

    public /* synthetic */ bo0(qo0 qo0Var, byte b) {
        this.a = b;
        this.b = qo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qo0 qo0Var = this.b;
        switch (b) {
            case 0:
                qo0Var.a(null);
                break;
            default:
                ol.d3(new bo0(qo0Var, (byte) 0));
                break;
        }
    }
}
