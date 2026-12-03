// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nla implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uoa b;

    public /* synthetic */ nla(uoa uoaVar, byte b) {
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
                int[] iArr = uoa.t2;
                kcaVar = new kca(uoaVar, rbbVar, (byte) 10);
                break;
        }
        ol.e3(kcaVar, 100L);
    }
}
