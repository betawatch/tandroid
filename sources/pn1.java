// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j2a b;

    public /* synthetic */ pn1(j2a j2aVar, byte b) {
        this.a = b;
        this.b = j2aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j2a j2aVar = this.b;
        switch (b) {
            case 0:
                if (!j2aVar.N) {
                    j2aVar.N = true;
                    j2aVar.a(new pn1(j2aVar, (byte) 2), false);
                    j2aVar.s.invalidate();
                    break;
                }
                break;
            case 1:
                j2aVar.dismiss();
                break;
            case 2:
                j2aVar.getClass();
                bm.f3(new pn1(j2aVar, (byte) 4));
                break;
            case 3:
                bm.f3(new pn1(j2aVar, (byte) 5));
                break;
            case 4:
                j2aVar.c();
                break;
            default:
                j2aVar.b();
                break;
        }
    }
}
