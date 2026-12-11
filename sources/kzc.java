// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class kzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nzc b;

    public /* synthetic */ kzc(nzc nzcVar, byte b) {
        this.a = b;
        this.b = nzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nzc nzcVar = this.b;
        switch (b) {
            case 0:
                nzcVar.performClick();
                break;
            default:
                nzcVar.h.invalidate();
                nzcVar.n.invalidate();
                nzcVar.e.invalidate();
                break;
        }
    }
}
