// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class in3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ gfc c;

    public /* synthetic */ in3(gfc gfcVar, String str) {
        this.c = gfcVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gfc gfcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                gfcVar.a(str);
                break;
            default:
                gl.d3(new v19(gfcVar, z09.c(str, gl.M(240.0f), a54.c, 0.75f, null), (byte) 4));
                break;
        }
    }

    public /* synthetic */ in3(String str, gfc gfcVar) {
        this.b = str;
        this.c = gfcVar;
    }
}
