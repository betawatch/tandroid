// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zkc b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ l75(zkc zkcVar, Exception exc, byte b) {
        this.a = b;
        this.b = zkcVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        zkc zkcVar = this.b;
        switch (b) {
            case 0:
                zkcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                zkcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                zkcVar.a(null, exc.getMessage());
                break;
            default:
                zkcVar.a(null, exc.getMessage());
                break;
        }
    }
}
