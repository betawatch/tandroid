// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class spc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xpc b;
    public final /* synthetic */ int c;

    public /* synthetic */ spc(xpc xpcVar, int i, byte b) {
        this.a = b;
        this.b = xpcVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xpc xpcVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new spc(xpcVar, i, (byte) 2));
                break;
            case 1:
                gl.d3(new spc(xpcVar, i, (byte) 3));
                break;
            case 2:
                xpcVar.c(i);
                break;
            default:
                xpcVar.a(i);
                break;
        }
    }
}
