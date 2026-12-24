// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ira implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kua b;

    public /* synthetic */ ira(kua kuaVar, byte b) {
        this.a = b;
        this.b = kuaVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        qma qmaVar;
        byte b = this.a;
        kua kuaVar = this.b;
        shb shbVar = (shb) obj;
        switch (b) {
            case 0:
                kuaVar.getClass();
                qmaVar = new qma(kuaVar, shbVar, (byte) 4);
                break;
            default:
                int[] iArr = kua.f2;
                qmaVar = new qma(kuaVar, shbVar, (byte) 4);
                break;
        }
        bm.h3(qmaVar, 100L);
    }
}
