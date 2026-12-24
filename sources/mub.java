// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mub implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svb b;

    public /* synthetic */ mub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                svbVar.j0(false);
                svbVar.i2 = null;
                break;
            case 1:
                svbVar.j0(false);
                svbVar.i2 = null;
                break;
            default:
                svbVar.T();
                break;
        }
    }
}
