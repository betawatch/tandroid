// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class aqa implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nsa b;

    public /* synthetic */ aqa(nsa nsaVar, byte b) {
        this.a = b;
        this.b = nsaVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        t8a t8aVar;
        byte b = this.a;
        nsa nsaVar = this.b;
        qfb qfbVar = (qfb) obj;
        switch (b) {
            case 0:
                nsaVar.getClass();
                t8aVar = new t8a(nsaVar, qfbVar, (byte) 17);
                break;
            default:
                int[] iArr = nsa.i2;
                t8aVar = new t8a(nsaVar, qfbVar, (byte) 17);
                break;
        }
        nm.i3(t8aVar, 100L);
    }
}
