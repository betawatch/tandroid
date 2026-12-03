// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class s9f implements f29 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ebc b;

    public /* synthetic */ s9f(ebc ebcVar, byte b) {
        this.a = b;
        this.b = ebcVar;
    }

    @Override // f29
    public final Object get() {
        byte b = this.a;
        ebc ebcVar = this.b;
        switch (b) {
            case 0:
                return ebcVar.a("FIREBASE_ML_SDK", new q54("json"), raf.y);
            case 1:
                return ebcVar.a("FIREBASE_ML_SDK", new q54("proto"), xk7.x);
            case 2:
                return ebcVar.a("FIREBASE_ML_SDK", new q54("json"), mpf.y);
            case 3:
                return ebcVar.a("FIREBASE_ML_SDK", new q54("proto"), rdf.E);
            case 4:
                return ebcVar.a("FIREBASE_ML_SDK", new q54("json"), kj5.E);
            case 5:
                return ebcVar.a("FIREBASE_ML_SDK", new q54("proto"), gl2.E);
            case 6:
                return ebcVar.a("FIREBASE_ML_SDK", new q54("json"), lhe.y);
            default:
                return ebcVar.a("FIREBASE_ML_SDK", new q54("proto"), xk7.E);
        }
    }
}
