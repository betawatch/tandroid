// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qka b;

    public /* synthetic */ oka(qka qkaVar, byte b) {
        this.a = b;
        this.b = qkaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        qka qkaVar = this.b;
        switch (b) {
            case 0:
                qkaVar.post(new oka(qkaVar, b2));
                break;
            default:
                qkaVar.c0.N0 = true;
                qkaVar.I.clear();
                qkaVar.J.clear();
                qkaVar.K.clear();
                qkaVar.invalidate();
                break;
        }
    }
}
