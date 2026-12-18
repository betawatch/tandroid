// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ok2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk2 b;

    public /* synthetic */ ok2(pk2 pk2Var, byte b) {
        this.a = b;
        this.b = pk2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pk2 pk2Var = this.b;
        switch (b) {
            case 0:
                za zaVar = pk2Var.a;
                if (zaVar != null) {
                    zaVar.k3.O(true);
                    break;
                }
                break;
            default:
                za zaVar2 = pk2Var.a;
                if (zaVar2 != null) {
                    zaVar2.k3.O(true);
                    break;
                }
                break;
        }
    }
}
