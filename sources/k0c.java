// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class k0c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t0c b;

    public /* synthetic */ k0c(t0c t0cVar, byte b) {
        this.a = b;
        this.b = t0cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t0c t0cVar = this.b;
        switch (b) {
            case 0:
                r0c r0cVar = t0cVar.N;
                if (r0cVar != null) {
                    long j = r0cVar.a;
                    if (j > 0) {
                        t0cVar.I = j;
                        break;
                    }
                }
                break;
            case 1:
                n0c n0cVar = t0cVar.a;
                if (n0cVar != null) {
                    n0cVar.S1();
                    break;
                }
                break;
            default:
                n0c n0cVar2 = t0cVar.a;
                if (n0cVar2 != null) {
                    n0cVar2.U();
                    break;
                }
                break;
        }
    }
}
