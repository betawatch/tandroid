// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b6d implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b6d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                d6d d6dVar = (d6d) obj2;
                if (((oz5) obj) == oz5.d && ((b = d6dVar.s) == 2 || b == 3)) {
                    d6dVar.s = (byte) 1;
                }
                d6dVar.h.run();
                break;
            default:
                ((xg3) obj2).m0(true);
                break;
        }
    }
}
