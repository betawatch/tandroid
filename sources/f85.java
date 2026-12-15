// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vmc b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ f85(vmc vmcVar, Exception exc, byte b) {
        this.a = b;
        this.b = vmcVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        vmc vmcVar = this.b;
        switch (b) {
            case 0:
                vmcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                vmcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                vmcVar.a(null, exc.getMessage());
                break;
            default:
                vmcVar.a(null, exc.getMessage());
                break;
        }
    }
}
