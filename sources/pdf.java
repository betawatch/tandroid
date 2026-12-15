// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class pdf implements x59 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ffc b;

    public /* synthetic */ pdf(ffc ffcVar, byte b) {
        this.a = b;
        this.b = ffcVar;
    }

    @Override // x59
    public final Object get() {
        byte b = this.a;
        ffc ffcVar = this.b;
        switch (b) {
            case 0:
                return ffcVar.a("FIREBASE_ML_SDK", new l64("json"), oef.y);
            case 1:
                return ffcVar.a("FIREBASE_ML_SDK", new l64("proto"), en7.x);
            case 2:
                return ffcVar.a("FIREBASE_ML_SDK", new l64("json"), ktf.y);
            case 3:
                return ffcVar.a("FIREBASE_ML_SDK", new l64("proto"), ohf.E);
            case 4:
                return ffcVar.a("FIREBASE_ML_SDK", new l64("json"), xl5.E);
            case 5:
                return ffcVar.a("FIREBASE_ML_SDK", new l64("proto"), bm2.E);
            case 6:
                return ffcVar.a("FIREBASE_ML_SDK", new l64("json"), kle.y);
            default:
                return ffcVar.a("FIREBASE_ML_SDK", new l64("proto"), en7.E);
        }
    }
}
