// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class e4i implements f79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f4f b;

    public /* synthetic */ e4i(f4f f4fVar, byte b) {
        this.a = b;
        this.b = f4fVar;
    }

    @Override // f79
    public final Object get() {
        byte b = this.a;
        f4f f4fVar = this.b;
        switch (b) {
            case 0:
                return f4fVar.a("FIREBASE_ML_SDK", new w64("json"), jbi.y);
            case 1:
                return f4fVar.a("FIREBASE_ML_SDK", new w64("proto"), d5i.y);
            case 2:
                return f4fVar.a("FIREBASE_ML_SDK", new w64("json"), ll2.H);
            case 3:
                return f4fVar.a("FIREBASE_ML_SDK", new w64("proto"), yji.H);
            case 4:
                return f4fVar.a("FIREBASE_ML_SDK", new w64("json"), ach.y);
            case 5:
                return f4fVar.a("FIREBASE_ML_SDK", new w64("proto"), lo7.y);
            case 6:
                return f4fVar.a("FIREBASE_ML_SDK", new w64("json"), d8i.I);
            default:
                return f4fVar.a("FIREBASE_ML_SDK", new w64("proto"), d5i.I);
        }
    }
}
