// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class twa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hza b;
    public final /* synthetic */ int c;

    public /* synthetic */ twa(hza hzaVar, int i, byte b) {
        this.a = b;
        this.b = hzaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hza hzaVar = this.b;
        switch (b) {
            case 0:
                hzaVar.h.scrollBy(0, i);
                break;
            case 1:
                hzaVar.h.scrollBy(0, i);
                break;
            default:
                hzaVar.h.scrollBy(0, i);
                break;
        }
    }
}
