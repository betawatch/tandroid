// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
