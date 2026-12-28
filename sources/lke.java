// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lke implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ple b;

    public /* synthetic */ lke(ple pleVar, byte b) {
        this.a = b;
        this.b = pleVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        ple pleVar = this.b;
        switch (b) {
            case 0:
                pleVar.s1 = ((Float) obj).floatValue();
                pleVar.C0.invalidate();
                pleVar.f1();
                break;
            case 1:
                pleVar.a2 = (ahd) obj;
                pleVar.Z1 = true;
                pleVar.u1(true);
                pleVar.Y1 = false;
                break;
            default:
                pleVar.g1((ji1) obj);
                break;
        }
    }
}
