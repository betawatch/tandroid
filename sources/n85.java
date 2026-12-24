// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vpc b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ n85(vpc vpcVar, Exception exc, byte b) {
        this.a = b;
        this.b = vpcVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        vpc vpcVar = this.b;
        switch (b) {
            case 0:
                vpcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                vpcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                vpcVar.a(null, exc.getMessage());
                break;
            default:
                vpcVar.a(null, exc.getMessage());
                break;
        }
    }
}
