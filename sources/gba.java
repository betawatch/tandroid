// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hba b;

    public /* synthetic */ gba(hba hbaVar, byte b) {
        this.a = b;
        this.b = hbaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hba hbaVar = this.b;
        switch (b) {
            case 0:
                hbaVar.dismiss();
                break;
            default:
                hbaVar.b();
                break;
        }
    }
}
