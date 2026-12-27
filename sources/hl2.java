// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hl2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ il2 b;

    public /* synthetic */ hl2(il2 il2Var, byte b) {
        this.a = b;
        this.b = il2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        il2 il2Var = this.b;
        switch (b) {
            case 0:
                za zaVar = il2Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
            default:
                za zaVar2 = il2Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    break;
                }
                break;
        }
    }
}
