// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v1d implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ x1d b;
    public final /* synthetic */ w1d c;
    public final /* synthetic */ l1d d;

    public /* synthetic */ v1d(x1d x1dVar, l1d l1dVar, w1d w1dVar) {
        this.b = x1dVar;
        this.d = l1dVar;
        this.c = w1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l1d l1dVar = this.d;
        w1d w1dVar = this.c;
        x1d x1dVar = this.b;
        switch (b) {
            case 0:
                if (l1dVar == null) {
                    if (w1dVar.e == null) {
                        x1dVar.e(w1dVar);
                        break;
                    } else {
                        x1dVar.c(w1dVar);
                        break;
                    }
                } else {
                    x1dVar.a(w1dVar, l1dVar);
                    break;
                }
            default:
                x1dVar.a(w1dVar, l1dVar);
                break;
        }
    }

    public /* synthetic */ v1d(x1d x1dVar, w1d w1dVar, l1d l1dVar) {
        this.b = x1dVar;
        this.c = w1dVar;
        this.d = l1dVar;
    }
}
