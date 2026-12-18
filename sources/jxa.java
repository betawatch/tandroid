// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jxa implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m0b b;

    public /* synthetic */ jxa(m0b m0bVar, byte b) {
        this.a = b;
        this.b = m0bVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        gka gkaVar;
        byte b = this.a;
        m0b m0bVar = this.b;
        pnb pnbVar = (pnb) obj;
        switch (b) {
            case 0:
                m0bVar.getClass();
                gkaVar = new gka(m0bVar, pnbVar, (byte) 13);
                break;
            default:
                int[] iArr = m0b.h2;
                gkaVar = new gka(m0bVar, pnbVar, (byte) 13);
                break;
        }
        cm.g3(gkaVar, 100L);
    }
}
