// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v3c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m4c b;

    public /* synthetic */ v3c(m4c m4cVar, byte b) {
        this.a = b;
        this.b = m4cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m4c m4cVar = this.b;
        switch (b) {
            case 0:
                if (m4cVar.i()) {
                    m4cVar.j();
                    break;
                }
                break;
            default:
                c4c c4cVar = m4cVar.K;
                c4cVar.B1(true);
                a4c a4cVar = m4cVar.y;
                a4cVar.B1(true);
                m4cVar.N.a(true, true);
                hm.V3(a4cVar);
                hm.V3(c4cVar);
                break;
        }
    }
}
