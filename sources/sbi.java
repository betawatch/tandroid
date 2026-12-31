// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class sbi implements x19 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mcf b;

    public /* synthetic */ sbi(mcf mcfVar, byte b) {
        this.a = b;
        this.b = mcfVar;
    }

    @Override // x19
    public final Object get() {
        byte b = this.a;
        mcf mcfVar = this.b;
        switch (b) {
            case 0:
                return mcfVar.a("FIREBASE_ML_SDK", new y44("json"), wii.y);
            case 1:
                return mcfVar.a("FIREBASE_ML_SDK", new y44("proto"), qci.y);
            case 2:
                return mcfVar.a("FIREBASE_ML_SDK", new y44("json"), yj2.H);
            case 3:
                return mcfVar.a("FIREBASE_ML_SDK", new y44("proto"), jri.H);
            case 4:
                return mcfVar.a("FIREBASE_ML_SDK", new y44("json"), ojh.H);
            case 5:
                return mcfVar.a("FIREBASE_ML_SDK", new y44("proto"), fk7.H);
            case 6:
                return mcfVar.a("FIREBASE_ML_SDK", new y44("json"), rfi.H);
            default:
                return mcfVar.a("FIREBASE_ML_SDK", new y44("proto"), qci.I);
        }
    }
}
