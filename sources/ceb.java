// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ceb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ peb b;

    public /* synthetic */ ceb(peb pebVar, byte b) {
        this.a = b;
        this.b = pebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        peb pebVar = this.b;
        switch (b) {
            case 0:
                pebVar.j1.f();
                break;
            case 1:
                pebVar.j1.f();
                break;
            case 2:
                pebVar.dismiss();
                py6.d0(pebVar.a).i2(pebVar.getContext(), pebVar.I1, 1, pebVar.B1, false, false);
                break;
            case 3:
                lj7.s1(pebVar.a).I3("stickers", pebVar.B1, 1, null);
                break;
            default:
                pebVar.dismiss();
                py6.d0(pebVar.a).i2(pebVar.getContext(), pebVar.I1, 1, pebVar.B1, false, false);
                break;
        }
    }
}
