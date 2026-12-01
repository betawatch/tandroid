// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
