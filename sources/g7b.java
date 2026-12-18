// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h7b b;
    public final /* synthetic */ int c;

    public /* synthetic */ g7b(h7b h7bVar, int i, byte b) {
        this.a = b;
        this.b = h7bVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        h7b h7bVar = this.b;
        switch (b) {
            case 0:
                h7bVar.post(new g7b(h7bVar, i, b2));
                break;
            default:
                if (i == h7bVar.h) {
                    h7bVar.f = false;
                    h7bVar.d = true;
                    h7bVar.b();
                    break;
                }
                break;
        }
    }
}
