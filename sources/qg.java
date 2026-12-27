// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ege b;
    public final /* synthetic */ long c;

    public /* synthetic */ qg(ege egeVar, long j, byte b) {
        this.a = b;
        this.b = egeVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ege egeVar = this.b;
        switch (b) {
            case 0:
                egeVar.a(Long.valueOf(j));
                break;
            default:
                egeVar.a(Long.valueOf(j));
                break;
        }
    }
}
