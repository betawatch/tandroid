// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hoa implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uqa b;

    public /* synthetic */ hoa(uqa uqaVar, byte b) {
        this.a = b;
        this.b = uqaVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        mda mdaVar;
        byte b = this.a;
        uqa uqaVar = this.b;
        xdb xdbVar = (xdb) obj;
        switch (b) {
            case 0:
                uqaVar.getClass();
                mdaVar = new mda(uqaVar, xdbVar, (byte) 12);
                break;
            default:
                int[] iArr = uqa.i2;
                mdaVar = new mda(uqaVar, xdbVar, (byte) 12);
                break;
        }
        nm.i3(mdaVar, 100L);
    }
}
