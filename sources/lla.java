// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lla implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uoa b;

    public /* synthetic */ lla(uoa uoaVar, byte b) {
        this.a = b;
        this.b = uoaVar;
    }

    @Override // qic
    public final void a(Object obj) {
        kca kcaVar;
        byte b = this.a;
        uoa uoaVar = this.b;
        rbb rbbVar = (rbb) obj;
        switch (b) {
            case 0:
                uoaVar.getClass();
                kcaVar = new kca(uoaVar, rbbVar, (byte) 10);
                break;
            default:
                int[] iArr = uoa.v2;
                kcaVar = new kca(uoaVar, rbbVar, (byte) 10);
                break;
        }
        pl.f3(kcaVar, 100L);
    }
}
