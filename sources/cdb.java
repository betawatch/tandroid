// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jeb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ cdb(jeb jebVar, boolean z, byte b) {
        this.a = b;
        this.b = jebVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                jebVar.d(z);
                break;
            case 1:
                if (!z) {
                    jebVar.K0.b(false, false);
                    break;
                }
                break;
            default:
                jebVar.S = null;
                jebVar.e = false;
                jebVar.p(z);
                break;
        }
    }
}
