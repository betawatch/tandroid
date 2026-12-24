// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eub implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ eub(svb svbVar, boolean z, byte b) {
        this.a = b;
        this.b = svbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                svbVar.V = null;
                svbVar.e = false;
                svbVar.p(z);
                break;
            case 1:
                svbVar.d(z);
                break;
            default:
                if (!z) {
                    svbVar.N0.b(false, false);
                    break;
                }
                break;
        }
    }
}
