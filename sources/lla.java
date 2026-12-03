// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
