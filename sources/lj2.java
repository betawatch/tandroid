// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj2 b;

    public /* synthetic */ lj2(mj2 mj2Var, byte b) {
        this.a = b;
        this.b = mj2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mj2 mj2Var = this.b;
        switch (b) {
            case 0:
                za zaVar = mj2Var.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                    break;
                }
                break;
            default:
                za zaVar2 = mj2Var.a;
                if (zaVar2 != null) {
                    zaVar2.h3.O(true);
                    break;
                }
                break;
        }
    }
}
