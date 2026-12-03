// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ si2 b;

    public /* synthetic */ ri2(si2 si2Var, byte b) {
        this.a = b;
        this.b = si2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        si2 si2Var = this.b;
        switch (b) {
            case 0:
                wa waVar = si2Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    break;
                }
                break;
            default:
                wa waVar2 = si2Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    break;
                }
                break;
        }
    }
}
