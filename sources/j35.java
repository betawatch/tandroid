// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class j35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s04 b;
    public final /* synthetic */ int c;

    public /* synthetic */ j35(s04 s04Var, int i, byte b) {
        this.a = b;
        this.b = s04Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        s04 s04Var = this.b;
        switch (b) {
            case 0:
                g07 g07Var = ((l35) ((oo3) s04Var.f).d).d;
                if (g07Var != null) {
                    g07Var.j(i);
                    break;
                }
                break;
            default:
                g07 g07Var2 = ((l35) ((oo3) s04Var.f).d).d;
                if (g07Var2 != null) {
                    g07Var2.k(i);
                    break;
                }
                break;
        }
    }
}
