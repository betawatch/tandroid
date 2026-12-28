// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uve implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nwe b;

    public /* synthetic */ uve(nwe nweVar, byte b) {
        this.a = b;
        this.b = nweVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nwe nweVar = this.b;
        switch (b) {
            case 0:
                if (nweVar.i()) {
                    nweVar.j();
                    break;
                }
                break;
            default:
                cwe cweVar = nweVar.N;
                cweVar.I1(true);
                awe aweVar = nweVar.y;
                aweVar.I1(true);
                nweVar.Q.a(true, true);
                nm.a4(aweVar);
                nm.a4(cweVar);
                break;
        }
    }
}
