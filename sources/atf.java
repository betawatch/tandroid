// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class atf implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ctf b;
    public final /* synthetic */ btf c;
    public final /* synthetic */ qsf d;

    public /* synthetic */ atf(ctf ctfVar, qsf qsfVar, btf btfVar) {
        this.b = ctfVar;
        this.d = qsfVar;
        this.c = btfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qsf qsfVar = this.d;
        btf btfVar = this.c;
        ctf ctfVar = this.b;
        switch (b) {
            case 0:
                if (qsfVar == null) {
                    if (btfVar.e == null) {
                        ctfVar.e(btfVar);
                        break;
                    } else {
                        ctfVar.c(btfVar);
                        break;
                    }
                } else {
                    ctfVar.a(btfVar, qsfVar);
                    break;
                }
            default:
                ctfVar.a(btfVar, qsfVar);
                break;
        }
    }

    public /* synthetic */ atf(ctf ctfVar, btf btfVar, qsf qsfVar) {
        this.b = ctfVar;
        this.c = btfVar;
        this.d = qsfVar;
    }
}
