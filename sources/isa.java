// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class isa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ psa b;

    public /* synthetic */ isa(psa psaVar, byte b) {
        this.a = b;
        this.b = psaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        psa psaVar = this.b;
        switch (b) {
            case 0:
                psaVar.F();
                break;
            default:
                psaVar.X();
                break;
        }
    }
}
