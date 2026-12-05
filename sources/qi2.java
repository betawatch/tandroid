// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ri2 b;

    public /* synthetic */ qi2(ri2 ri2Var, byte b) {
        this.a = b;
        this.b = ri2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ri2 ri2Var = this.b;
        switch (b) {
            case 0:
                wa waVar = ri2Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    break;
                }
                break;
            default:
                wa waVar2 = ri2Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    break;
                }
                break;
        }
    }
}
