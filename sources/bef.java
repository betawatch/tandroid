// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bef implements b69 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ofc b;

    public /* synthetic */ bef(ofc ofcVar, byte b) {
        this.a = b;
        this.b = ofcVar;
    }

    @Override // b69
    public final Object get() {
        byte b = this.a;
        ofc ofcVar = this.b;
        switch (b) {
            case 0:
                return ofcVar.a("FIREBASE_ML_SDK", new o64("json"), aff.y);
            case 1:
                return ofcVar.a("FIREBASE_ML_SDK", new o64("proto"), in7.x);
            case 2:
                return ofcVar.a("FIREBASE_ML_SDK", new o64("json"), wtf.y);
            case 3:
                return ofcVar.a("FIREBASE_ML_SDK", new o64("proto"), aif.E);
            case 4:
                return ofcVar.a("FIREBASE_ML_SDK", new o64("json"), am5.E);
            case 5:
                return ofcVar.a("FIREBASE_ML_SDK", new o64("proto"), bm2.E);
            case 6:
                return ofcVar.a("FIREBASE_ML_SDK", new o64("json"), wle.y);
            default:
                return ofcVar.a("FIREBASE_ML_SDK", new o64("proto"), in7.E);
        }
    }
}
