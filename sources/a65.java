// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjc b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ a65(yjc yjcVar, Exception exc, byte b) {
        this.a = b;
        this.b = yjcVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        yjc yjcVar = this.b;
        switch (b) {
            case 0:
                yjcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                yjcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                yjcVar.a(null, exc.getMessage());
                break;
            default:
                yjcVar.a(null, exc.getMessage());
                break;
        }
    }
}
