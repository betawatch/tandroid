// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cnc b;
    public final /* synthetic */ long c;

    public /* synthetic */ qf(cnc cncVar, long j, byte b) {
        this.a = b;
        this.b = cncVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        cnc cncVar = this.b;
        switch (b) {
            case 0:
                cncVar.a(Long.valueOf(j));
                break;
            default:
                cncVar.a(Long.valueOf(j));
                break;
        }
    }
}
