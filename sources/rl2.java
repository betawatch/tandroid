// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rl2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl2 b;

    public /* synthetic */ rl2(sl2 sl2Var, byte b) {
        this.a = b;
        this.b = sl2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sl2 sl2Var = this.b;
        switch (b) {
            case 0:
                za zaVar = sl2Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
            default:
                za zaVar2 = sl2Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    break;
                }
                break;
        }
    }
}
