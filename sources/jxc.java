// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oxc b;
    public final /* synthetic */ int c;

    public /* synthetic */ jxc(oxc oxcVar, int i, byte b) {
        this.a = b;
        this.b = oxcVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        oxc oxcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new jxc(oxcVar, i, (byte) 2));
                break;
            case 1:
                bm.f3(new jxc(oxcVar, i, (byte) 3));
                break;
            case 2:
                oxcVar.c(i);
                break;
            default:
                oxcVar.a(i);
                break;
        }
    }
}
