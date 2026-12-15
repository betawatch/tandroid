// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class def implements d69 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfc b;

    public /* synthetic */ def(qfc qfcVar, byte b) {
        this.a = b;
        this.b = qfcVar;
    }

    @Override // d69
    public final Object get() {
        byte b = this.a;
        qfc qfcVar = this.b;
        switch (b) {
            case 0:
                return qfcVar.a("FIREBASE_ML_SDK", new o64("json"), cff.y);
            case 1:
                return qfcVar.a("FIREBASE_ML_SDK", new o64("proto"), kn7.x);
            case 2:
                return qfcVar.a("FIREBASE_ML_SDK", new o64("json"), ytf.y);
            case 3:
                return qfcVar.a("FIREBASE_ML_SDK", new o64("proto"), cif.E);
            case 4:
                return qfcVar.a("FIREBASE_ML_SDK", new o64("json"), cm5.E);
            case 5:
                return qfcVar.a("FIREBASE_ML_SDK", new o64("proto"), bm2.E);
            case 6:
                return qfcVar.a("FIREBASE_ML_SDK", new o64("json"), yle.y);
            default:
                return qfcVar.a("FIREBASE_ML_SDK", new o64("proto"), kn7.E);
        }
    }
}
