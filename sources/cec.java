// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kec b;

    public /* synthetic */ cec(kec kecVar, byte b) {
        this.a = b;
        this.b = kecVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kec kecVar = this.b;
        switch (b) {
            case 0:
                kecVar.b(false);
                break;
            case 1:
                kecVar.c();
                break;
            default:
                kecVar.b(false);
                break;
        }
    }
}
