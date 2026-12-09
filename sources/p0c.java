// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p0c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y0c b;

    public /* synthetic */ p0c(y0c y0cVar, byte b) {
        this.a = b;
        this.b = y0cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y0c y0cVar = this.b;
        switch (b) {
            case 0:
                w0c w0cVar = y0cVar.N;
                if (w0cVar != null) {
                    long j = w0cVar.a;
                    if (j > 0) {
                        y0cVar.I = j;
                        break;
                    }
                }
                break;
            case 1:
                s0c s0cVar = y0cVar.a;
                if (s0cVar != null) {
                    s0cVar.T1();
                    break;
                }
                break;
            default:
                s0c s0cVar2 = y0cVar.a;
                if (s0cVar2 != null) {
                    s0cVar2.U();
                    break;
                }
                break;
        }
    }
}
