// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class iva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d0b b;
    public final /* synthetic */ nxc c;

    public /* synthetic */ iva(d0b d0bVar, nxc nxcVar, byte b) {
        this.a = b;
        this.b = d0bVar;
        this.c = nxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nxc nxcVar = this.c;
        d0b d0bVar = this.b;
        switch (b) {
            case 0:
                if (d0bVar instanceof kh9) {
                    ((kh9) d0bVar).t(nxcVar);
                    break;
                }
                break;
            default:
                if (d0bVar instanceof kh9) {
                    ((kh9) d0bVar).t(nxcVar);
                    break;
                }
                break;
        }
    }
}
