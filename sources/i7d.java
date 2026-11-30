// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i7d implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i7d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                k7d k7dVar = (k7d) obj2;
                if (((wz5) obj) == wz5.d && ((b = k7dVar.s) == 2 || b == 3)) {
                    k7dVar.s = (byte) 1;
                }
                k7dVar.h.run();
                break;
            default:
                ((ag3) obj2).m0(true);
                break;
        }
    }
}
