// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
