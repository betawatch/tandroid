// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class r9f implements f29 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ebc b;

    public /* synthetic */ r9f(ebc ebcVar, byte b) {
        this.a = b;
        this.b = ebcVar;
    }

    @Override // f29
    public final Object get() {
        byte b = this.a;
        ebc ebcVar = this.b;
        switch (b) {
            case 0:
                return ebcVar.a("FIREBASE_ML_SDK", new r54("json"), qaf.y);
            case 1:
                return ebcVar.a("FIREBASE_ML_SDK", new r54("proto"), xk7.x);
            case 2:
                return ebcVar.a("FIREBASE_ML_SDK", new r54("json"), lpf.y);
            case 3:
                return ebcVar.a("FIREBASE_ML_SDK", new r54("proto"), qdf.E);
            case 4:
                return ebcVar.a("FIREBASE_ML_SDK", new r54("json"), lj5.E);
            case 5:
                return ebcVar.a("FIREBASE_ML_SDK", new r54("proto"), hl2.E);
            case 6:
                return ebcVar.a("FIREBASE_ML_SDK", new r54("json"), khe.y);
            default:
                return ebcVar.a("FIREBASE_ML_SDK", new r54("proto"), xk7.E);
        }
    }
}
