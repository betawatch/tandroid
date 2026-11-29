// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pa5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qa5 b;

    public /* synthetic */ pa5(qa5 qa5Var, byte b) {
        this.a = b;
        this.b = qa5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qa5 qa5Var = this.b;
        switch (b) {
            case 0:
                tb tbVar = qa5Var.b;
                if (tbVar != null) {
                    tbVar.setVisibility(0);
                }
                hm.d3(new pa5(qa5Var, (byte) 2), 16L);
                break;
            case 1:
                tb tbVar2 = qa5Var.b;
                if (tbVar2 != null) {
                    tbVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                qa5Var.b();
                break;
        }
    }
}
