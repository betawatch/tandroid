// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aab b;

    public /* synthetic */ k9b(aab aabVar, byte b) {
        this.a = b;
        this.b = aabVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aab aabVar = this.b;
        switch (b) {
            case 0:
                aabVar.J1 = true;
                aabVar.z0(null);
                bm.g3(new k9b(aabVar, (byte) 1), 240L);
                break;
            case 1:
                aabVar.dismiss();
                break;
            default:
                p9b p9bVar = aabVar.o1;
                p9bVar.G = false;
                p9bVar.invalidate();
                break;
        }
    }
}
