// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
