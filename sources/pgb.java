// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qgb b;
    public final /* synthetic */ long c;

    public /* synthetic */ pgb(qgb qgbVar, long j, byte b) {
        this.a = b;
        this.b = qgbVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qgb qgbVar = this.b;
        switch (b) {
            case 0:
                qgbVar.q.c0(qgbVar.b, qgbVar.c, this.c, true, true, qgbVar.n);
                break;
            default:
                qgbVar.q.c0(qgbVar.b, qgbVar.c, this.c, true, true, qgbVar.n);
                break;
        }
    }
}
