// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lsb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qtb b;

    public /* synthetic */ lsb(qtb qtbVar, byte b) {
        this.a = b;
        this.b = qtbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qtb qtbVar = this.b;
        switch (b) {
            case 0:
                qtbVar.j0(false);
                qtbVar.i2 = null;
                break;
            default:
                qtbVar.T();
                break;
        }
    }
}
