// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r6c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i7c b;

    public /* synthetic */ r6c(i7c i7cVar, byte b) {
        this.a = b;
        this.b = i7cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i7c i7cVar = this.b;
        switch (b) {
            case 0:
                if (i7cVar.i()) {
                    i7cVar.j();
                    break;
                }
                break;
            default:
                y6c y6cVar = i7cVar.K;
                y6cVar.G1(true);
                w6c w6cVar = i7cVar.y;
                w6cVar.G1(true);
                i7cVar.N.a(true, true);
                ol.W3(w6cVar);
                ol.W3(y6cVar);
                break;
        }
    }
}
