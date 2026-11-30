// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh2 b;

    public /* synthetic */ jh2(kh2 kh2Var, byte b) {
        this.a = b;
        this.b = kh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kh2 kh2Var = this.b;
        switch (b) {
            case 0:
                va vaVar = kh2Var.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
                    break;
                }
                break;
            default:
                va vaVar2 = kh2Var.a;
                if (vaVar2 != null) {
                    vaVar2.g3.O(true);
                    break;
                }
                break;
        }
    }
}
