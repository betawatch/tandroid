// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jic b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ s55(jic jicVar, Exception exc, byte b) {
        this.a = b;
        this.b = jicVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        jic jicVar = this.b;
        switch (b) {
            case 0:
                jicVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                jicVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                jicVar.a(null, exc.getMessage());
                break;
            default:
                jicVar.a(null, exc.getMessage());
                break;
        }
    }
}
