// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo0 implements mo0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h8c b;

    public /* synthetic */ oo0(h8c h8cVar, byte b) {
        this.a = b;
        this.b = h8cVar;
    }

    @Override // mo0
    public final int n(h8c h8cVar, boolean z) {
        byte b = this.a;
        h8c h8cVar2 = this.b;
        switch (b) {
            case 0:
                if (fie.d(hwc.w0, h8cVar2)) {
                    return l8c.q1(ol6.e(262144) ? 0.85f : 0.76f, l8c.u0(l8c.De, h8cVar));
                }
                return or2.p(l8c.u0(l8c.De, h8cVar), j38.d4);
            case 1:
                if (fie.d(hwc.w0, h8cVar2)) {
                    return l8c.q1(ol6.e(262144) ? 0.85f : 0.76f, l8c.u0(l8c.Ne, h8cVar));
                }
                return or2.p(l8c.u0(z ? l8c.m8 : l8c.Ne, h8cVar), j38.d4);
            default:
                if (fie.d(hwc.w0, h8cVar2)) {
                    return l8c.E(l8c.q1(ol6.e(262144) ? 0.85f : 0.76f, l8c.u0(l8c.Ne, h8cVar)), h8cVar);
                }
                return l8c.E(or2.p(l8c.u0(z ? l8c.m8 : l8c.Ne, h8cVar), j38.d4), h8cVar);
        }
    }
}
