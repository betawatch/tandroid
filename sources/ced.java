// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ced implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ded b;

    public /* synthetic */ ced(ded dedVar, byte b) {
        this.a = b;
        this.b = dedVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ded dedVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new ced(dedVar, (byte) 1));
                break;
            default:
                dedVar.a();
                break;
        }
    }
}
