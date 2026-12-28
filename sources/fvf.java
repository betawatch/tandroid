// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fvf implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hvf b;

    public /* synthetic */ fvf(hvf hvfVar, byte b) {
        this.a = b;
        this.b = hvfVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        hvf hvfVar = this.b;
        jvf jvfVar = (jvf) obj;
        switch (b) {
            case 0:
                hvfVar.l = null;
                hvfVar.i = true;
                k2d k2dVar = hvfVar.j;
                if (k2dVar != null) {
                    jvf.o(k2dVar);
                }
                hvfVar.j = jvfVar.c;
                hvfVar.c();
                break;
            default:
                hvfVar.l = null;
                hvfVar.i = true;
                k2d k2dVar2 = hvfVar.j;
                if (k2dVar2 != null) {
                    jvf.o(k2dVar2);
                }
                hvfVar.j = jvfVar.c;
                hvfVar.c();
                break;
        }
    }
}
