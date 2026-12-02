// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
