// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class opf implements od9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dpc b;

    public /* synthetic */ opf(dpc dpcVar, byte b) {
        this.a = b;
        this.b = dpcVar;
    }

    @Override // od9
    public final Object get() {
        byte b = this.a;
        dpc dpcVar = this.b;
        switch (b) {
            case 0:
                return dpcVar.a("FIREBASE_ML_SDK", new pa4("json"), twf.y);
            case 1:
                return dpcVar.a("FIREBASE_ML_SDK", new pa4("proto"), mqf.y);
            case 2:
                return dpcVar.a("FIREBASE_ML_SDK", new pa4("json"), fo2.H);
            case 3:
                return dpcVar.a("FIREBASE_ML_SDK", new pa4("proto"), h5g.H);
            case 4:
                return dpcVar.a("FIREBASE_ML_SDK", new pa4("json"), jxe.y);
            case 5:
                return dpcVar.a("FIREBASE_ML_SDK", new pa4("proto"), zt7.y);
            case 6:
                return dpcVar.a("FIREBASE_ML_SDK", new pa4("json"), ntf.I);
            default:
                return dpcVar.a("FIREBASE_ML_SDK", new pa4("proto"), mqf.I);
        }
    }
}
