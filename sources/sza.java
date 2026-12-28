// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class sza implements v7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;

    public /* synthetic */ sza(c3b c3bVar, byte b) {
        this.a = b;
        this.b = c3bVar;
    }

    @Override // v7f
    public final Object run() {
        byte b = this.a;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                return c3bVar.i();
            default:
                if (c3bVar.L) {
                    return null;
                }
                return c3bVar.U0();
        }
    }
}
