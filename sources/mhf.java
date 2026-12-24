// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class mhf implements x79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gic b;

    public /* synthetic */ mhf(gic gicVar, byte b) {
        this.a = b;
        this.b = gicVar;
    }

    @Override // x79
    public final Object get() {
        byte b = this.a;
        gic gicVar = this.b;
        switch (b) {
            case 0:
                return gicVar.a("FIREBASE_ML_SDK", new m64("json"), lif.y);
            case 1:
                return gicVar.a("FIREBASE_ML_SDK", new m64("proto"), mo7.x);
            case 2:
                return gicVar.a("FIREBASE_ML_SDK", new m64("json"), gxf.y);
            case 3:
                return gicVar.a("FIREBASE_ML_SDK", new m64("proto"), llf.E);
            case 4:
                return gicVar.a("FIREBASE_ML_SDK", new m64("json"), nm5.E);
            case 5:
                return gicVar.a("FIREBASE_ML_SDK", new m64("proto"), bm2.E);
            case 6:
                return gicVar.a("FIREBASE_ML_SDK", new m64("json"), gpe.y);
            default:
                return gicVar.a("FIREBASE_ML_SDK", new m64("proto"), mo7.E);
        }
    }
}
