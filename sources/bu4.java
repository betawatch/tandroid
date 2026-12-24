// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k8c b;

    public /* synthetic */ bu4(k8c k8cVar, byte b) {
        this.a = b;
        this.b = k8cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k8c k8cVar = this.b;
        switch (b) {
            case 0:
                j38.e().k(j38.C4, k8cVar, Boolean.TRUE, null, -1);
                break;
            default:
                k8cVar.r();
                break;
        }
    }
}
