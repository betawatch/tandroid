// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m0b b;
    public final /* synthetic */ int c;

    public /* synthetic */ uwa(m0b m0bVar, int i, byte b) {
        this.a = b;
        this.b = m0bVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        m0b m0bVar = this.b;
        switch (b) {
            case 0:
                m0bVar.Z0(i, m0bVar.a1, m0bVar.i1);
                break;
            case 1:
                m0bVar.s1(i, false);
                break;
            case 2:
                m0bVar.t1(i);
                break;
            case 3:
                m0bVar.a1(i, m0bVar.a1, m0bVar.i1);
                break;
            default:
                m0bVar.t1(i);
                break;
        }
    }
}
