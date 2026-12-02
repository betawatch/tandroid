// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class s8f implements o19 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lac b;

    public /* synthetic */ s8f(lac lacVar, byte b) {
        this.a = b;
        this.b = lacVar;
    }

    @Override // o19
    public final Object get() {
        byte b = this.a;
        lac lacVar = this.b;
        switch (b) {
            case 0:
                return lacVar.a("FIREBASE_ML_SDK", new v44("json"), r9f.y);
            case 1:
                return lacVar.a("FIREBASE_ML_SDK", new v44("proto"), dk7.x);
            case 2:
                return lacVar.a("FIREBASE_ML_SDK", new v44("json"), mof.y);
            case 3:
                return lacVar.a("FIREBASE_ML_SDK", new v44("proto"), rcf.E);
            case 4:
                return lacVar.a("FIREBASE_ML_SDK", new v44("json"), pi5.E);
            case 5:
                return lacVar.a("FIREBASE_ML_SDK", new v44("proto"), tk2.E);
            case 6:
                return lacVar.a("FIREBASE_ML_SDK", new v44("json"), nge.y);
            default:
                return lacVar.a("FIREBASE_ML_SDK", new v44("proto"), dk7.E);
        }
    }
}
