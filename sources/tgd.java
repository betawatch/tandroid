// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tgd implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ vgd b;
    public final /* synthetic */ ugd c;
    public final /* synthetic */ jgd d;

    public /* synthetic */ tgd(vgd vgdVar, jgd jgdVar, ugd ugdVar) {
        this.b = vgdVar;
        this.d = jgdVar;
        this.c = ugdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jgd jgdVar = this.d;
        ugd ugdVar = this.c;
        vgd vgdVar = this.b;
        switch (b) {
            case 0:
                if (jgdVar == null) {
                    if (ugdVar.e == null) {
                        vgdVar.e(ugdVar);
                        break;
                    } else {
                        vgdVar.c(ugdVar);
                        break;
                    }
                } else {
                    vgdVar.a(ugdVar, jgdVar);
                    break;
                }
            default:
                vgdVar.a(ugdVar, jgdVar);
                break;
        }
    }

    public /* synthetic */ tgd(vgd vgdVar, ugd ugdVar, jgd jgdVar) {
        this.b = vgdVar;
        this.c = ugdVar;
        this.d = jgdVar;
    }
}
