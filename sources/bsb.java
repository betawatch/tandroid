// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bsb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qtb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ bsb(qtb qtbVar, boolean z, byte b) {
        this.a = b;
        this.b = qtbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        qtb qtbVar = this.b;
        switch (b) {
            case 0:
                qtbVar.V = null;
                qtbVar.e = false;
                qtbVar.p(z);
                break;
            case 1:
                qtbVar.d(z);
                break;
            default:
                if (!z) {
                    qtbVar.N0.b(false, false);
                    break;
                }
                break;
        }
    }
}
