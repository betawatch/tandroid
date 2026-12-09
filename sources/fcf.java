// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class fcf implements g59 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sdc b;

    public /* synthetic */ fcf(sdc sdcVar, byte b) {
        this.a = b;
        this.b = sdcVar;
    }

    @Override // g59
    public final Object get() {
        byte b = this.a;
        sdc sdcVar = this.b;
        switch (b) {
            case 0:
                return sdcVar.a("FIREBASE_ML_SDK", new z54("json"), edf.y);
            case 1:
                return sdcVar.a("FIREBASE_ML_SDK", new z54("proto"), um7.x);
            case 2:
                return sdcVar.a("FIREBASE_ML_SDK", new z54("json"), zrf.y);
            case 3:
                return sdcVar.a("FIREBASE_ML_SDK", new z54("proto"), egf.E);
            case 4:
                return sdcVar.a("FIREBASE_ML_SDK", new z54("json"), dl5.E);
            case 5:
                return sdcVar.a("FIREBASE_ML_SDK", new z54("proto"), pl2.E);
            case 6:
                return sdcVar.a("FIREBASE_ML_SDK", new z54("json"), yje.y);
            default:
                return sdcVar.a("FIREBASE_ML_SDK", new z54("proto"), um7.E);
        }
    }
}
