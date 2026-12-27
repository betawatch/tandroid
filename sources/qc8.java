// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qub b;

    public /* synthetic */ qc8(qub qubVar, byte b) {
        this.a = b;
        this.b = qubVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qub qubVar = this.b;
        switch (b) {
            case 0:
                id8 id8Var = qubVar.U1;
                if (id8Var != null) {
                    id8Var.E0();
                    break;
                }
                break;
            default:
                qubVar.k2.t1.setVisibility(8);
                break;
        }
    }
}
