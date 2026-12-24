// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cqc b;
    public final /* synthetic */ long c;

    public /* synthetic */ qf(cqc cqcVar, long j, byte b) {
        this.a = b;
        this.b = cqcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        cqc cqcVar = this.b;
        switch (b) {
            case 0:
                cqcVar.a(Long.valueOf(j));
                break;
            default:
                cqcVar.a(Long.valueOf(j));
                break;
        }
    }
}
