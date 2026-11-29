// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oyc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ qyc b;
    public final /* synthetic */ pyc c;
    public final /* synthetic */ fyc d;

    public /* synthetic */ oyc(qyc qycVar, fyc fycVar, pyc pycVar) {
        this.b = qycVar;
        this.d = fycVar;
        this.c = pycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fyc fycVar = this.d;
        pyc pycVar = this.c;
        qyc qycVar = this.b;
        switch (b) {
            case 0:
                if (fycVar == null) {
                    if (pycVar.e == null) {
                        qycVar.e(pycVar);
                        break;
                    } else {
                        qycVar.c(pycVar);
                        break;
                    }
                } else {
                    qycVar.a(pycVar, fycVar);
                    break;
                }
            default:
                qycVar.a(pycVar, fycVar);
                break;
        }
    }

    public /* synthetic */ oyc(qyc qycVar, pyc pycVar, fyc fycVar) {
        this.b = qycVar;
        this.c = pycVar;
        this.d = fycVar;
    }
}
