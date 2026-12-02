// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l4c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m4c b;

    public /* synthetic */ l4c(m4c m4cVar, byte b) {
        this.a = b;
        this.b = m4cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m4c m4cVar = this.b;
        switch (b) {
            case 0:
                m4cVar.F = null;
                if (m4cVar.G != -1) {
                    m4cVar.H.getNotificationCenter().j(m4cVar.G);
                    m4cVar.G = -1;
                    break;
                }
                break;
            default:
                m4cVar.F = null;
                if (m4cVar.G != -1) {
                    m4cVar.H.getNotificationCenter().j(m4cVar.G);
                    m4cVar.G = -1;
                    break;
                }
                break;
        }
    }
}
