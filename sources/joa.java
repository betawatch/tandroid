// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class joa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ loa b;

    public /* synthetic */ joa(loa loaVar, byte b) {
        this.a = b;
        this.b = loaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        loa loaVar = this.b;
        switch (b) {
            case 0:
                loaVar.post(new joa(loaVar, b2));
                break;
            default:
                loaVar.c0.N0 = true;
                loaVar.I.clear();
                loaVar.J.clear();
                loaVar.K.clear();
                loaVar.invalidate();
                break;
        }
    }
}
