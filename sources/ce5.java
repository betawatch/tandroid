// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ce5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dyc b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ ce5(dyc dycVar, Exception exc, byte b) {
        this.a = b;
        this.b = dycVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        dyc dycVar = this.b;
        switch (b) {
            case 0:
                dycVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                dycVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                dycVar.a(null, exc.getMessage());
                break;
            default:
                dycVar.a(null, exc.getMessage());
                break;
        }
    }
}
