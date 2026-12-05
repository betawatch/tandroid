// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m4b b;
    public final /* synthetic */ long c;

    public /* synthetic */ l4b(m4b m4bVar, long j, byte b) {
        this.a = b;
        this.b = m4bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m4b m4bVar = this.b;
        switch (b) {
            case 0:
                m4bVar.q.c0(m4bVar.b, m4bVar.c, this.c, true, true, m4bVar.n);
                break;
            default:
                m4bVar.q.c0(m4bVar.b, m4bVar.c, this.c, true, true, m4bVar.n);
                break;
        }
    }
}
