// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;
    public final /* synthetic */ qz4 c;

    public /* synthetic */ oxa(q0b q0bVar, qz4 qz4Var, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = qz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qz4 qz4Var = this.c;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                if (qz4Var != null) {
                    qz4Var.dismiss();
                    q0bVar.M0 = true;
                }
                q0bVar.dismiss();
                break;
            default:
                if (qz4Var != null) {
                    qz4Var.dismiss();
                    q0bVar.M0 = true;
                }
                q0bVar.dismiss();
                break;
        }
    }
}
