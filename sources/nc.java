// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oc b;

    public /* synthetic */ nc(oc ocVar, byte b) {
        this.a = b;
        this.b = ocVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oc ocVar = this.b;
        switch (b) {
            case 0:
                ocVar.invalidateSelf();
                break;
            case 1:
            default:
                ocVar.a();
                break;
        }
    }
}
