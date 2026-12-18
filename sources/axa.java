// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class axa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m0b b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ axa(m0b m0bVar, boolean z, byte b) {
        this.a = b;
        this.b = m0bVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        m0b m0bVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    m0bVar.d0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    m0bVar.h0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
