// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class lhf implements x79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fic b;

    public /* synthetic */ lhf(fic ficVar, byte b) {
        this.a = b;
        this.b = ficVar;
    }

    @Override // x79
    public final Object get() {
        byte b = this.a;
        fic ficVar = this.b;
        switch (b) {
            case 0:
                return ficVar.a("FIREBASE_ML_SDK", new m64("json"), kif.y);
            case 1:
                return ficVar.a("FIREBASE_ML_SDK", new m64("proto"), mo7.x);
            case 2:
                return ficVar.a("FIREBASE_ML_SDK", new m64("json"), gxf.y);
            case 3:
                return ficVar.a("FIREBASE_ML_SDK", new m64("proto"), klf.E);
            case 4:
                return ficVar.a("FIREBASE_ML_SDK", new m64("json"), nm5.E);
            case 5:
                return ficVar.a("FIREBASE_ML_SDK", new m64("proto"), bm2.E);
            case 6:
                return ficVar.a("FIREBASE_ML_SDK", new m64("json"), gpe.y);
            default:
                return ficVar.a("FIREBASE_ML_SDK", new m64("proto"), mo7.E);
        }
    }
}
