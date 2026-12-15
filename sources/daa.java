// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class daa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eaa b;

    public /* synthetic */ daa(eaa eaaVar, byte b) {
        this.a = b;
        this.b = eaaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eaa eaaVar = this.b;
        switch (b) {
            case 0:
                eaaVar.dismiss();
                break;
            default:
                eaaVar.b();
                break;
        }
    }
}
