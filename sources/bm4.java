// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oqb b;

    public /* synthetic */ bm4(oqb oqbVar, byte b) {
        this.a = b;
        this.b = oqbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oqb oqbVar = this.b;
        switch (b) {
            case 0:
                ep7.e().k(ep7.w4, oqbVar, Boolean.TRUE, null, -1);
                break;
            default:
                oqbVar.r();
                break;
        }
    }
}
