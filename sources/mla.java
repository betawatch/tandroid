// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mla implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ toa b;

    public /* synthetic */ mla(toa toaVar, byte b) {
        this.a = b;
        this.b = toaVar;
    }

    @Override // pic
    public final void a(Object obj) {
        jca jcaVar;
        byte b = this.a;
        toa toaVar = this.b;
        qbb qbbVar = (qbb) obj;
        switch (b) {
            case 0:
                toaVar.getClass();
                jcaVar = new jca(toaVar, qbbVar, (byte) 10);
                break;
            default:
                int[] iArr = toa.t2;
                jcaVar = new jca(toaVar, qbbVar, (byte) 10);
                break;
        }
        ol.e3(jcaVar, 100L);
    }
}
