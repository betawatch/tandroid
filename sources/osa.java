// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class osa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ata b;

    public /* synthetic */ osa(ata ataVar, byte b) {
        this.a = b;
        this.b = ataVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ata ataVar = this.b;
        switch (b) {
            case 0:
                ataVar.j0();
                break;
            case 1:
                l21.u(ataVar.getParentActivity(), on6.M0(2131752113, null));
                break;
            default:
                ataVar.c.k3.O(true);
                break;
        }
    }
}
