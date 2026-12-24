// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d5c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m5c b;

    public /* synthetic */ d5c(m5c m5cVar, byte b) {
        this.a = b;
        this.b = m5cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m5c m5cVar = this.b;
        switch (b) {
            case 0:
                m5cVar.x();
                break;
            case 1:
                k5c k5cVar = m5cVar.N;
                if (k5cVar != null) {
                    long j = k5cVar.a;
                    if (j > 0) {
                        m5cVar.I = j;
                        break;
                    }
                }
                break;
            case 2:
                f5c f5cVar = m5cVar.a;
                if (f5cVar != null) {
                    f5cVar.c0();
                    break;
                }
                break;
            default:
                f5c f5cVar2 = m5cVar.a;
                if (f5cVar2 != null) {
                    f5cVar2.t();
                    break;
                }
                break;
        }
    }
}
