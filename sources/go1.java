// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class go1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cba b;

    public /* synthetic */ go1(cba cbaVar, byte b) {
        this.a = b;
        this.b = cbaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cba cbaVar = this.b;
        switch (b) {
            case 0:
                if (!cbaVar.Q) {
                    cbaVar.Q = true;
                    cbaVar.a(new go1(cbaVar, (byte) 2), false);
                    cbaVar.s.invalidate();
                    break;
                }
                break;
            case 1:
                cbaVar.dismiss();
                break;
            case 2:
                cbaVar.getClass();
                cm.f3(new go1(cbaVar, (byte) 4));
                break;
            case 3:
                cm.f3(new go1(cbaVar, (byte) 5));
                break;
            case 4:
                cbaVar.c();
                break;
            default:
                cbaVar.b();
                break;
        }
    }
}
