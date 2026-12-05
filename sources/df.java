// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class df implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkc b;
    public final /* synthetic */ long c;

    public /* synthetic */ df(fkc fkcVar, long j, byte b) {
        this.a = b;
        this.b = fkcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                fkcVar.a(Long.valueOf(j));
                break;
            default:
                fkcVar.a(Long.valueOf(j));
                break;
        }
    }
}
