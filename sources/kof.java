// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class kof implements vc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ goc b;

    public /* synthetic */ kof(goc gocVar, byte b) {
        this.a = b;
        this.b = gocVar;
    }

    @Override // vc9
    public final Object get() {
        byte b = this.a;
        goc gocVar = this.b;
        switch (b) {
            case 0:
                return gocVar.a("FIREBASE_ML_SDK", new k94("json"), pvf.y);
            case 1:
                return gocVar.a("FIREBASE_ML_SDK", new k94("proto"), ipf.y);
            case 2:
                return gocVar.a("FIREBASE_ML_SDK", new k94("json"), en2.H);
            case 3:
                return gocVar.a("FIREBASE_ML_SDK", new k94("proto"), e4g.H);
            case 4:
                return gocVar.a("FIREBASE_ML_SDK", new k94("json"), ewe.y);
            case 5:
                return gocVar.a("FIREBASE_ML_SDK", new k94("proto"), bt7.y);
            case 6:
                return gocVar.a("FIREBASE_ML_SDK", new k94("json"), jsf.I);
            default:
                return gocVar.a("FIREBASE_ML_SDK", new k94("proto"), ipf.I);
        }
    }
}
