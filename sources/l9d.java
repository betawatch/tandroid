// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l9d implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l9d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                n9d n9dVar = (n9d) obj2;
                if (((p16) obj) == p16.d && ((b = n9dVar.s) == 2 || b == 3)) {
                    n9dVar.s = (byte) 1;
                }
                n9dVar.h.run();
                break;
            default:
                ((nh3) obj2).m0(true);
                break;
        }
    }
}
