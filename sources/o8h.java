// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class o8h implements kd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e8e b;

    public /* synthetic */ o8h(e8e e8eVar, byte b) {
        this.a = b;
        this.b = e8eVar;
    }

    @Override // kd9
    public final Object get() {
        byte b = this.a;
        e8e e8eVar = this.b;
        switch (b) {
            case 0:
                return e8eVar.a("FIREBASE_ML_SDK", new ka4("json"), tfh.y);
            case 1:
                return e8eVar.a("FIREBASE_ML_SDK", new ka4("proto"), m9h.y);
            case 2:
                return e8eVar.a("FIREBASE_ML_SDK", new ka4("json"), yn2.H);
            case 3:
                return e8eVar.a("FIREBASE_ML_SDK", new ka4("proto"), hoh.H);
            case 4:
                return e8eVar.a("FIREBASE_ML_SDK", new ka4("json"), jgg.y);
            case 5:
                return e8eVar.a("FIREBASE_ML_SDK", new ka4("proto"), vt7.y);
            case 6:
                return e8eVar.a("FIREBASE_ML_SDK", new ka4("json"), nch.I);
            default:
                return e8eVar.a("FIREBASE_ML_SDK", new ka4("proto"), m9h.I);
        }
    }
}
