// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g3a b;

    public /* synthetic */ ln1(g3a g3aVar, byte b) {
        this.a = b;
        this.b = g3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g3a g3aVar = this.b;
        switch (b) {
            case 0:
                if (!g3aVar.N) {
                    g3aVar.N = true;
                    g3aVar.a(new ln1(g3aVar, (byte) 2), false);
                    g3aVar.s.invalidate();
                    break;
                }
                break;
            case 1:
                g3aVar.dismiss();
                break;
            case 2:
                g3aVar.getClass();
                bm.f3(new ln1(g3aVar, (byte) 4));
                break;
            case 3:
                bm.f3(new ln1(g3aVar, (byte) 5));
                break;
            case 4:
                g3aVar.c();
                break;
            default:
                g3aVar.b();
                break;
        }
    }
}
