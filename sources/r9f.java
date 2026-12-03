// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class r9f implements e29 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dbc b;

    public /* synthetic */ r9f(dbc dbcVar, byte b) {
        this.a = b;
        this.b = dbcVar;
    }

    @Override // e29
    public final Object get() {
        byte b = this.a;
        dbc dbcVar = this.b;
        switch (b) {
            case 0:
                return dbcVar.a("FIREBASE_ML_SDK", new q54("json"), qaf.y);
            case 1:
                return dbcVar.a("FIREBASE_ML_SDK", new q54("proto"), wk7.x);
            case 2:
                return dbcVar.a("FIREBASE_ML_SDK", new q54("json"), lpf.y);
            case 3:
                return dbcVar.a("FIREBASE_ML_SDK", new q54("proto"), qdf.E);
            case 4:
                return dbcVar.a("FIREBASE_ML_SDK", new q54("json"), jj5.E);
            case 5:
                return dbcVar.a("FIREBASE_ML_SDK", new q54("proto"), gl2.E);
            case 6:
                return dbcVar.a("FIREBASE_ML_SDK", new q54("json"), khe.y);
            default:
                return dbcVar.a("FIREBASE_ML_SDK", new q54("proto"), wk7.E);
        }
    }
}
