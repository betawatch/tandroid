// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pc5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qc5 b;

    public /* synthetic */ pc5(qc5 qc5Var, byte b) {
        this.a = b;
        this.b = qc5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qc5 qc5Var = this.b;
        switch (b) {
            case 0:
                tb tbVar = qc5Var.b;
                if (tbVar != null) {
                    tbVar.setVisibility(0);
                }
                ol.e3(new pc5(qc5Var, (byte) 2), 16L);
                break;
            case 1:
                tb tbVar2 = qc5Var.b;
                if (tbVar2 != null) {
                    tbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                qc5Var.b();
                break;
        }
    }
}
