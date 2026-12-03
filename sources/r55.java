// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class r55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jic b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ r55(jic jicVar, Exception exc, byte b) {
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
