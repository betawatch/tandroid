// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pbd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qbd b;

    public /* synthetic */ pbd(qbd qbdVar, byte b) {
        this.a = b;
        this.b = qbdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qbd qbdVar = this.b;
        switch (b) {
            case 0:
                cm.f3(new pbd(qbdVar, (byte) 1));
                break;
            default:
                qbdVar.a();
                break;
        }
    }
}
