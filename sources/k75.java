// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class k75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qkc b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ k75(qkc qkcVar, Exception exc, byte b) {
        this.a = b;
        this.b = qkcVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        qkc qkcVar = this.b;
        switch (b) {
            case 0:
                qkcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                qkcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                qkcVar.a(null, exc.getMessage());
                break;
            default:
                qkcVar.a(null, exc.getMessage());
                break;
        }
    }
}
