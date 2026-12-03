// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zja b;

    public /* synthetic */ uia(zja zjaVar, byte b) {
        this.a = b;
        this.b = zjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zja zjaVar = this.b;
        switch (b) {
            case 0:
                zjaVar.r2 = true;
                kt4 kt4Var = zjaVar.p2;
                kt4Var.r.setText("");
                pl.G3(kt4Var.r);
                break;
            default:
                sk6 sk6Var = new sk6((byte) 24);
                if (!zjaVar.d) {
                    sk6Var.run();
                    break;
                } else {
                    kt4 kt4Var2 = zjaVar.p2;
                    if (kt4Var2 != null) {
                        pl.v1(kt4Var2.r);
                    }
                    pl.f3(sk6Var, 300L);
                    break;
                }
        }
    }
}
