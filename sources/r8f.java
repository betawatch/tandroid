// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class r8f implements n19 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iac b;

    public /* synthetic */ r8f(iac iacVar, byte b) {
        this.a = b;
        this.b = iacVar;
    }

    @Override // n19
    public final Object get() {
        byte b = this.a;
        iac iacVar = this.b;
        switch (b) {
            case 0:
                return iacVar.a("FIREBASE_ML_SDK", new w44("json"), q9f.y);
            case 1:
                return iacVar.a("FIREBASE_ML_SDK", new w44("proto"), dk7.x);
            case 2:
                return iacVar.a("FIREBASE_ML_SDK", new w44("json"), lof.y);
            case 3:
                return iacVar.a("FIREBASE_ML_SDK", new w44("proto"), qcf.E);
            case 4:
                return iacVar.a("FIREBASE_ML_SDK", new w44("json"), qi5.E);
            case 5:
                return iacVar.a("FIREBASE_ML_SDK", new w44("proto"), tk2.E);
            case 6:
                return iacVar.a("FIREBASE_ML_SDK", new w44("json"), mge.y);
            default:
                return iacVar.a("FIREBASE_ML_SDK", new w44("proto"), dk7.E);
        }
    }
}
