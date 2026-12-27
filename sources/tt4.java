// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eqd b;

    public /* synthetic */ tt4(eqd eqdVar, byte b) {
        this.a = b;
        this.b = eqdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eqd eqdVar = this.b;
        switch (b) {
            case 0:
                q28.e().k(q28.C4, eqdVar, Boolean.TRUE, null, -1);
                break;
            default:
                eqdVar.r();
                break;
        }
    }
}
