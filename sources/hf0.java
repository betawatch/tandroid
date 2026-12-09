// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hf0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cy4 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hf0(cy4 cy4Var, Object obj, byte b) {
        this.a = b;
        this.b = cy4Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        cy4 cy4Var = this.b;
        switch (b) {
            case 0:
                if (cy4Var.a == 0) {
                    cy4Var.t(obj);
                    break;
                }
                break;
            default:
                int i = cy4Var.a - 1;
                cy4Var.a = i;
                if (i == 0) {
                    cy4Var.t(obj);
                    break;
                }
                break;
        }
    }
}
