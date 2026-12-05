// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class gbf implements m39 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ scc b;

    public /* synthetic */ gbf(scc sccVar, byte b) {
        this.a = b;
        this.b = sccVar;
    }

    @Override // m39
    public final Object get() {
        byte b = this.a;
        scc sccVar = this.b;
        switch (b) {
            case 0:
                return sccVar.a("FIREBASE_ML_SDK", new r54("json"), fcf.y);
            case 1:
                return sccVar.a("FIREBASE_ML_SDK", new r54("proto"), il7.x);
            case 2:
                return sccVar.a("FIREBASE_ML_SDK", new r54("json"), arf.y);
            case 3:
                return sccVar.a("FIREBASE_ML_SDK", new r54("proto"), fff.E);
            case 4:
                return sccVar.a("FIREBASE_ML_SDK", new r54("json"), tj5.E);
            case 5:
                return sccVar.a("FIREBASE_ML_SDK", new r54("proto"), gl2.E);
            case 6:
                return sccVar.a("FIREBASE_ML_SDK", new r54("json"), aje.y);
            default:
                return sccVar.a("FIREBASE_ML_SDK", new r54("proto"), il7.E);
        }
    }
}
