// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p6f implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u6f b;

    public /* synthetic */ p6f(u6f u6fVar, byte b) {
        this.a = b;
        this.b = u6fVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        u6f u6fVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                u6fVar.dismiss();
                break;
            default:
                u6fVar.h2 = (String) obj;
                uaa uaaVar = u6fVar.o2;
                nm.r(uaaVar);
                nm.i3(uaaVar, 350L);
                break;
        }
    }
}
