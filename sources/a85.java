// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jmc b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ a85(jmc jmcVar, Exception exc, byte b) {
        this.a = b;
        this.b = jmcVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        jmc jmcVar = this.b;
        switch (b) {
            case 0:
                jmcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                jmcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                jmcVar.a(null, exc.getMessage());
                break;
            default:
                jmcVar.a(null, exc.getMessage());
                break;
        }
    }
}
