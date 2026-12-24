// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ijd implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ kjd b;
    public final /* synthetic */ jjd c;
    public final /* synthetic */ xid d;

    public /* synthetic */ ijd(kjd kjdVar, xid xidVar, jjd jjdVar) {
        this.b = kjdVar;
        this.d = xidVar;
        this.c = jjdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xid xidVar = this.d;
        jjd jjdVar = this.c;
        kjd kjdVar = this.b;
        switch (b) {
            case 0:
                if (xidVar == null) {
                    if (jjdVar.e == null) {
                        kjdVar.e(jjdVar);
                        break;
                    } else {
                        kjdVar.c(jjdVar);
                        break;
                    }
                } else {
                    kjdVar.a(jjdVar, xidVar);
                    break;
                }
            default:
                kjdVar.a(jjdVar, xidVar);
                break;
        }
    }

    public /* synthetic */ ijd(kjd kjdVar, jjd jjdVar, xid xidVar) {
        this.b = kjdVar;
        this.c = jjdVar;
        this.d = xidVar;
    }
}
