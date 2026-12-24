// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qpb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tpb b;

    public /* synthetic */ qpb(tpb tpbVar, byte b) {
        this.a = b;
        this.b = tpbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tpb tpbVar = this.b;
        switch (b) {
            case 0:
                tpbVar.e();
                break;
            default:
                tpbVar.b();
                break;
        }
    }
}
