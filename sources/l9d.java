// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l9d implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l9d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                n9d n9dVar = (n9d) obj2;
                if (((n16) obj) == n16.d && ((b = n9dVar.s) == 2 || b == 3)) {
                    n9dVar.s = (byte) 1;
                }
                n9dVar.h.run();
                break;
            default:
                ((mh3) obj2).m0(true);
                break;
        }
    }
}
