// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class in1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g5a b;

    public /* synthetic */ in1(g5a g5aVar, byte b) {
        this.a = b;
        this.b = g5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g5a g5aVar = this.b;
        switch (b) {
            case 0:
                if (!g5aVar.N) {
                    g5aVar.N = true;
                    g5aVar.a(new in1(g5aVar, (byte) 2), false);
                    g5aVar.s.invalidate();
                    break;
                }
                break;
            case 1:
                g5aVar.dismiss();
                break;
            case 2:
                g5aVar.getClass();
                bm.g3(new in1(g5aVar, (byte) 4));
                break;
            case 3:
                bm.g3(new in1(g5aVar, (byte) 5));
                break;
            case 4:
                g5aVar.c();
                break;
            default:
                g5aVar.b();
                break;
        }
    }
}
