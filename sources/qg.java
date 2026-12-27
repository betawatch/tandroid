// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qhe b;
    public final /* synthetic */ long c;

    public /* synthetic */ qg(qhe qheVar, long j, byte b) {
        this.a = b;
        this.b = qheVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                qheVar.a(Long.valueOf(j));
                break;
            default:
                qheVar.a(Long.valueOf(j));
                break;
        }
    }
}
