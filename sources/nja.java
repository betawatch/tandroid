// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oja b;

    public /* synthetic */ nja(oja ojaVar, byte b) {
        this.a = b;
        this.b = ojaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oja ojaVar = this.b;
        switch (b) {
            case 0:
                ojaVar.dismiss();
                break;
            default:
                ojaVar.b();
                break;
        }
    }
}
